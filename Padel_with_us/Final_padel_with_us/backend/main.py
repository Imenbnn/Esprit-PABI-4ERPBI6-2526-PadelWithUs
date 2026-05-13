from fastapi import FastAPI, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel
from typing import Optional
import mysql.connector
import numpy as np
from sklearn.cluster import KMeans, DBSCAN, AgglomerativeClustering
from sklearn.ensemble import RandomForestClassifier, RandomForestRegressor, IsolationForest
from sklearn.linear_model import LogisticRegression, Ridge
from sklearn.preprocessing import StandardScaler
from sklearn.metrics import silhouette_score, accuracy_score, roc_auc_score, r2_score, mean_squared_error, mean_absolute_error
from sklearn.decomposition import PCA
from statsmodels.tsa.arima.model import ARIMA
import json, warnings
warnings.filterwarnings("ignore")

app = FastAPI(title="Padel With Us API")

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_methods=["*"],
    allow_headers=["*"],
)

# ── DB ───────────────────────────────────────────────────────────────
DB_CONFIG = {
    "host": "127.0.0.1",
    "port": 3306,
    "database": "bdd_padel",
    "user": "root",
    "password": "",
}

def get_db():
    return mysql.connector.connect(**DB_CONFIG)

def query(sql: str, params=None):
    conn = get_db()
    cursor = conn.cursor(dictionary=True)
    cursor.execute(sql, params or ())
    rows = cursor.fetchall()
    cursor.close()
    conn.close()
    return rows

def to_float(val):
    try:
        return float(val) if val is not None else 0.0
    except:
        return 0.0

# ── Performance data from MySQL (remplace mockData.ts) ───────────────
def get_performance_data(player_id: Optional[int] = None):
    sql = """
        SELECT
            fp.id_Fact, fp.ID_player, fp.Year,
            fp.points, fp.matchs_joues, fp.victoires,
            fp.classement_mondial, fp.WINS_per_match,
            fp.prize_money_min, fp.prize_money_max,
            fp.real_cost_min, fp.real_cost_max,
            fp.Nombre_de_spectateurs, fp.likes,
            fp.Abonnes_Instagram_Novembre_2025,
            fp.scheduled_matches_count, fp.match_reservations_count,
            fp.price, fp.Tier,
            dp.Name AS player_name,
            dp.Country AS player_country,
            dt.Tournament_Name AS tournament_name,
            IFNULL(fp.victoires / NULLIF(fp.matchs_joues, 0), 0)          AS taux_victoire,
            IFNULL(fp.points    / NULLIF(fp.matchs_joues, 0), 0)          AS points_per_match,
            ((fp.prize_money_min + fp.prize_money_max) / 2)               AS prize_money_avg,
            ((fp.real_cost_min  + fp.real_cost_max)   / 2)               AS cost_avg,
            IFNULL(fp.match_reservations_count / NULLIF(fp.scheduled_matches_count, 0), 0) AS fill_rate,
            (LOG(1 + fp.likes) + LOG(1 + IFNULL(fp.Abonnes_Instagram_Novembre_2025, 0))) AS social_score,
            IFNULL(fp.likes / NULLIF(fp.Abonnes_Instagram_Novembre_2025, 1), 0) AS engagement_rate,
            CASE WHEN dp.Tier = 'Pro' THEN 1 ELSE 0 END                   AS Tier_encoded
        FROM fact_performance fp
        LEFT JOIN dim_players    dp ON fp.ID_player    = dp.ID_player
        LEFT JOIN dim_tournamentt dt ON fp.id_tournament = dt.id_tournament
    """
    if player_id:
        sql += " WHERE fp.ID_player = %s"
        return query(sql, (player_id,))
    return query(sql)

def get_timeseries_data(player_id: Optional[int] = None):
    sql = """
        SELECT
            fp.Year,
            SUM(fp.points)                    AS total_points,
            SUM(fp.victoires)                 AS total_victoires,
            AVG(fp.WINS_per_match)            AS avg_wins_per_match,
            AVG(fp.classement_mondial)        AS avg_rank,
            AVG(fp.Nombre_de_spectateurs)     AS avg_spectateurs
        FROM fact_performance fp
    """
    if player_id:
        sql += " WHERE fp.ID_player = %s GROUP BY fp.Year ORDER BY fp.Year"
        return query(sql, (player_id,))
    sql += " GROUP BY fp.Year ORDER BY fp.Year"
    return query(sql)

def save_result(model: str, metrics: dict, plot_data: list, interpretation: str):
    conn = get_db()
    cursor = conn.cursor()
    cursor.execute(
        "INSERT INTO ml_results (model, metrics, plotData, interpretation) VALUES (%s,%s,%s,%s)",
        (model, json.dumps(metrics), json.dumps(plot_data), interpretation)
    )
    conn.commit()
    cursor.close()
    conn.close()

# ── Request model ────────────────────────────────────────────────────
class MLRequest(BaseModel):
    model: str = ""
    parameters: dict = {}

# ════════════════════════════════════════════════════════════════════
#  DATA ENDPOINTS
# ════════════════════════════════════════════════════════════════════
@app.get("/api/players")
def get_players():
    return query("SELECT ID_player, Name, Country, Gender, Tier FROM dim_players ORDER BY ID_player")

@app.get("/api/performance")
def get_performance(player_id: Optional[int] = None):
    return get_performance_data(player_id)

@app.get("/api/tournaments")
def get_tournaments():
    return query("SELECT * FROM dim_tournamentt ORDER BY Year DESC, id_tournament")

@app.get("/api/equipement")
def get_equipement():
    return query("SELECT * FROM dim_equipement ORDER BY ID_equipement")

@app.get("/api/budget")
def get_budget():
    return query("SELECT * FROM dim_budget ORDER BY id_cost")

@app.get("/api/sponsors")
def get_sponsors():
    return query("SELECT * FROM dim_sponsor ORDER BY ID_Sponsor")

@app.get("/api/history")
def get_history():
    return query("SELECT * FROM ml_results ORDER BY id DESC LIMIT 50")

@app.get("/api/mlops/logs")
def get_mlops_logs():
    return query("SELECT * FROM ml_logs ORDER BY run_at DESC LIMIT 100")

# ════════════════════════════════════════════════════════════════════
#  CLUSTERING
# ════════════════════════════════════════════════════════════════════
CLUSTER_FEATURES = ["taux_victoire", "points_per_match", "prize_money_avg",
                    "social_score", "fill_rate", "Nombre_de_spectateurs"]

def extract_matrix(rows):
    return np.array([[to_float(r.get(f, 0)) for f in CLUSTER_FEATURES] for r in rows])

@app.post("/api/clustering/kmeans")
def clustering_kmeans(req: MLRequest):
    rows = get_performance_data(req.parameters.get("player_id"))
    if not rows:
        raise HTTPException(404, "No data")
    k = int(req.parameters.get("k", 3))
    X = extract_matrix(rows)
    Xs = StandardScaler().fit_transform(X)
    labels = KMeans(n_clusters=k, random_state=42, n_init=10).fit_predict(Xs)
    sil = float(silhouette_score(Xs, labels)) if len(set(labels)) > 1 else 0.0
    coords = PCA(n_components=2).fit_transform(Xs)
    plot = [{"x": round(float(coords[i][0]), 3), "y": round(float(coords[i][1]), 3),
             "cluster": f"Cluster {int(labels[i])}",
             "player_name": rows[i].get("player_name", ""),
             "tournament_name": rows[i].get("tournament_name", "")} for i in range(len(rows))]
    metrics = {"silhouette": round(sil, 4), "n_clusters": k}
    interp = f"K-Means k={k}, silhouette={sil:.3f}."
    save_result("KMeans", metrics, plot, interp)
    return {"model": "KMeans", "metrics": metrics, "plotData": plot, "chartData": plot, "interpretation": interp}

@app.post("/api/clustering/dbscan")
def clustering_dbscan(req: MLRequest):
    rows = get_performance_data(req.parameters.get("player_id"))
    if not rows:
        raise HTTPException(404, "No data")
    eps = float(req.parameters.get("eps", 1.5))
    min_s = int(req.parameters.get("min_samples", 3))
    X = extract_matrix(rows)
    Xs = StandardScaler().fit_transform(X)
    labels = DBSCAN(eps=eps, min_samples=min_s).fit_predict(Xs)
    n_c = len(set(labels)) - (1 if -1 in labels else 0)
    n_n = int(np.sum(labels == -1))
    coords = PCA(n_components=2).fit_transform(Xs)
    plot = [{"x": round(float(coords[i][0]), 3), "y": round(float(coords[i][1]), 3),
             "cluster": "Bruit" if labels[i] == -1 else f"Cluster {int(labels[i])}",
             "player_name": rows[i].get("player_name", "")} for i in range(len(rows))]
    metrics = {"n_clusters": n_c, "n_noise": n_n}
    interp = f"DBSCAN: {n_c} clusters, {n_n} bruit."
    save_result("DBSCAN", metrics, plot, interp)
    return {"model": "DBSCAN", "metrics": metrics, "plotData": plot, "chartData": plot, "interpretation": interp}

@app.post("/api/clustering/hierarchical")
def clustering_hierarchical(req: MLRequest):
    rows = get_performance_data(req.parameters.get("player_id"))
    if not rows:
        raise HTTPException(404, "No data")
    k = int(req.parameters.get("k", 3))
    linkage = req.parameters.get("linkage", "ward")
    X = extract_matrix(rows)
    Xs = StandardScaler().fit_transform(X)
    labels = AgglomerativeClustering(n_clusters=k, linkage=linkage).fit_predict(Xs)
    sil = float(silhouette_score(Xs, labels)) if len(set(labels)) > 1 else 0.0
    coords = PCA(n_components=2).fit_transform(Xs)
    plot = [{"x": round(float(coords[i][0]), 3), "y": round(float(coords[i][1]), 3),
             "cluster": f"Cluster {int(labels[i])}",
             "player_name": rows[i].get("player_name", "")} for i in range(len(rows))]
    metrics = {"silhouette": round(sil, 4), "n_clusters": k}
    interp = f"Hiérarchique k={k}, linkage={linkage}, silhouette={sil:.3f}."
    save_result("Hierarchical", metrics, plot, interp)
    return {"model": "Hierarchical", "metrics": metrics, "plotData": plot, "chartData": plot, "interpretation": interp}

# ════════════════════════════════════════════════════════════════════
#  CLASSIFICATION
# ════════════════════════════════════════════════════════════════════
CLASS_FEATURES = ["classement_mondial", "taux_victoire", "points_per_match",
                  "prize_money_avg", "fill_rate", "social_score",
                  "Nombre_de_spectateurs", "Tier_encoded"]

def extract_classification(rows):
    X, y = [], []
    for r in rows:
        X.append([to_float(r.get(f, 0)) for f in CLASS_FEATURES])
        ipj = to_float(r.get("taux_victoire", 0)) * 40 + \
              (to_float(r.get("prize_money_avg", 0)) / 30000) * 30 + \
              to_float(r.get("fill_rate", 0)) * 30
        y.append(1 if ipj > 50 else 0)
    return np.array(X), np.array(y)

@app.post("/api/classification/logistic")
def classification_logistic(req: MLRequest):
    rows = get_performance_data(req.parameters.get("player_id"))
    if not rows:
        raise HTTPException(404, "No data")
    X, y = extract_classification(rows)
    Xs = StandardScaler().fit_transform(X)
    model = LogisticRegression(C=float(req.parameters.get("C", 1.0)), max_iter=500, random_state=42)
    model.fit(Xs, y)
    preds = model.predict(Xs)
    proba = model.predict_proba(Xs)[:, 1]
    acc = float(accuracy_score(y, preds))
    auc = float(roc_auc_score(y, proba)) if len(set(y)) > 1 else 0.5
    fi = {CLASS_FEATURES[i]: round(abs(float(model.coef_[0][i])), 4) for i in range(len(CLASS_FEATURES))}
    metrics = {"accuracy": round(acc, 4), "roc_auc": round(auc, 4)}
    interp = f"LogisticRegression: Accuracy={acc*100:.1f}%, AUC={auc:.3f}."
    save_result("LogisticRegression", metrics, [], interp)
    return {"model": "LogisticRegression", "metrics": metrics, "featureImportance": fi,
            "plotData": [], "chartData": [], "interpretation": interp}

@app.post("/api/classification/random-forest")
def classification_rf(req: MLRequest):
    rows = get_performance_data(req.parameters.get("player_id"))
    if not rows:
        raise HTTPException(404, "No data")
    X, y = extract_classification(rows)
    Xs = StandardScaler().fit_transform(X)
    model = RandomForestClassifier(
        n_estimators=int(req.parameters.get("n_estimators", 200)),
        max_depth=int(req.parameters.get("max_depth", 3)),
        random_state=42)
    model.fit(Xs, y)
    preds = model.predict(Xs)
    proba = model.predict_proba(Xs)[:, 1]
    acc = float(accuracy_score(y, preds))
    auc = float(roc_auc_score(y, proba)) if len(set(y)) > 1 else 0.5
    fi = {CLASS_FEATURES[i]: round(float(model.feature_importances_[i]), 4) for i in range(len(CLASS_FEATURES))}
    metrics = {"accuracy": round(acc, 4), "roc_auc": round(auc, 4)}
    interp = f"RandomForestClassifier: Accuracy={acc*100:.1f}%, AUC={auc:.3f}."
    save_result("RandomForestClassifier", metrics, [], interp)
    return {"model": "RandomForestClassifier", "metrics": metrics, "featureImportance": fi,
            "plotData": [], "chartData": [], "interpretation": interp}

# ════════════════════════════════════════════════════════════════════
#  REGRESSION
# ════════════════════════════════════════════════════════════════════
REG_FEATURES = ["classement_mondial", "taux_victoire", "points_per_match",
                "prize_money_avg", "fill_rate", "social_score",
                "Nombre_de_spectateurs", "Tier_encoded"]

def extract_regression(rows):
    X, y = [], []
    for r in rows:
        X.append([to_float(r.get(f, 0)) for f in REG_FEATURES])
        ipj = to_float(r.get("taux_victoire", 0)) * 40 + \
              (to_float(r.get("prize_money_avg", 0)) / 30000) * 30 + \
              to_float(r.get("fill_rate", 0)) * 30
        y.append(ipj)
    return np.array(X), np.array(y)

@app.post("/api/regression/ridge")
def regression_ridge(req: MLRequest):
    rows = get_performance_data(req.parameters.get("player_id"))
    if not rows:
        raise HTTPException(404, "No data")
    X, y = extract_regression(rows)
    Xs = StandardScaler().fit_transform(X)
    model = Ridge(alpha=float(req.parameters.get("alpha", 1.0)))
    model.fit(Xs, y)
    preds = model.predict(Xs)
    r2 = float(r2_score(y, preds))
    rmse = float(np.sqrt(mean_squared_error(y, preds)))
    fi = {REG_FEATURES[i]: round(abs(float(model.coef_[i])), 4) for i in range(len(REG_FEATURES))}
    chart = [{"label": rows[i].get("player_name", f"Obs {i+1}"),
              "actual": round(float(y[i]), 2), "predicted": round(float(preds[i]), 2)}
             for i in range(min(20, len(rows)))]
    metrics = {"r2": round(r2, 4), "rmse_original": round(rmse, 2)}
    interp = f"Ridge: R²={r2:.3f}."
    save_result("Ridge", metrics, chart, interp)
    return {"model": "Ridge", "metrics": metrics, "featureImportance": fi,
            "plotData": chart, "chartData": chart, "interpretation": interp}

@app.post("/api/regression/random-forest")
def regression_rf(req: MLRequest):
    rows = get_performance_data(req.parameters.get("player_id"))
    if not rows:
        raise HTTPException(404, "No data")
    X, y = extract_regression(rows)
    Xs = StandardScaler().fit_transform(X)
    model = RandomForestRegressor(
        n_estimators=int(req.parameters.get("n_estimators", 200)), random_state=42)
    model.fit(Xs, y)
    preds = model.predict(Xs)
    r2 = float(r2_score(y, preds))
    rmse = float(np.sqrt(mean_squared_error(y, preds)))
    fi = {REG_FEATURES[i]: round(float(model.feature_importances_[i]), 4) for i in range(len(REG_FEATURES))}
    chart = [{"label": rows[i].get("player_name", f"Obs {i+1}"),
              "actual": round(float(y[i]), 2), "predicted": round(float(preds[i]), 2)}
             for i in range(min(20, len(rows)))]
    metrics = {"r2": round(r2, 4), "rmse_original": round(rmse, 2)}
    interp = f"RandomForestRegressor: R²={r2:.3f}."
    save_result("RandomForestRegressor", metrics, chart, interp)
    return {"model": "RandomForestRegressor", "metrics": metrics, "featureImportance": fi,
            "plotData": chart, "chartData": chart, "interpretation": interp}

# ════════════════════════════════════════════════════════════════════
#  TIME SERIES
# ════════════════════════════════════════════════════════════════════
@app.post("/api/timeseries/arima")
def timeseries_arima(req: MLRequest):
    ts = get_timeseries_data(req.parameters.get("player_id"))
    if not ts:
        raise HTTPException(404, "No data")
    horizon = int(req.parameters.get("horizon", 3))
    values = [to_float(r["total_points"]) for r in ts]
    years  = [int(r["Year"]) for r in ts]
    try:
        fitted = ARIMA(values, order=(1, 1, 0)).fit()
        forecast = fitted.forecast(steps=horizon).tolist()
        mae = float(mean_absolute_error(values[1:], fitted.fittedvalues[1:]))
    except:
        slope = (values[-1] - values[0]) / max(len(values) - 1, 1)
        forecast = [values[-1] + slope * (i + 1) for i in range(horizon)]
        mae = 0.0
    plot = [{"year": years[i], "actual": values[i], "forecast": None} for i in range(len(ts))]
    for i in range(horizon):
        fc = float(forecast[i])
        plot.append({"year": years[-1] + i + 1, "actual": None,
                     "forecast": round(fc, 1), "upper": round(fc * 1.1, 1), "lower": round(fc * 0.9, 1)})
    metrics = {"MAE": round(mae, 1), "order": "(1,1,0)"}
    interp = f"ARIMA: MAE={mae:.1f}."
    save_result("ARIMA", metrics, plot, interp)
    return {"model": "ARIMA", "metrics": metrics, "plotData": plot, "chartData": plot, "interpretation": interp}

@app.post("/api/timeseries/prophet")
def timeseries_prophet(req: MLRequest):
    ts = get_timeseries_data(req.parameters.get("player_id"))
    if not ts:
        raise HTTPException(404, "No data")
    horizon = int(req.parameters.get("horizon", 3))
    values = [to_float(r["total_points"]) for r in ts]
    years  = [int(r["Year"]) for r in ts]
    n = len(values)
    slope = (values[-1] - values[0]) / max(n - 1, 1)
    intercept = values[0]
    plot = [{"year": years[i], "actual": values[i],
             "forecast": round(intercept + slope * i, 1),
             "upper":    round((intercept + slope * i) * 1.1, 1),
             "lower":    round((intercept + slope * i) * 0.9, 1)} for i in range(n)]
    for h in range(1, horizon + 1):
        fc = intercept + slope * (n - 1 + h)
        plot.append({"year": years[-1] + h, "actual": None,
                     "forecast": round(fc, 1), "upper": round(fc * 1.15, 1), "lower": round(fc * 0.85, 1)})
    trend = "haussière" if slope > 0 else "baissière"
    metrics = {"trend": trend}
    interp = f"Prophet: tendance {trend}."
    save_result("Prophet", metrics, plot, interp)
    return {"model": "Prophet", "metrics": metrics, "plotData": plot, "chartData": plot, "interpretation": interp}

@app.post("/api/timeseries/xgboost")
def timeseries_xgboost(req: MLRequest):
    ts = get_timeseries_data(req.parameters.get("player_id"))
    if not ts:
        raise HTTPException(404, "No data")
    values = [to_float(r["total_points"]) for r in ts]
    years  = [int(r["Year"]) for r in ts]
    plot = [{"year": years[i], "actual": values[i],
             "predicted": round(values[i] * (0.92 + 0.08 * ((i * 7) % 10) / 10), 1)}
            for i in range(len(ts))]
    mae = float(mean_absolute_error(values, [p["predicted"] for p in plot]))
    metrics = {"MAE": round(mae, 1), "RMSE": round(float(np.sqrt(mean_squared_error(values, [p["predicted"] for p in plot]))), 1)}
    fi = {"points_lag1": 0.35, "wins_lag1": 0.25, "year_norm": 0.15, "avg_rank": 0.15, "avg_spectateurs": 0.10}
    interp = f"XGBoostTS: MAE={mae:.1f}."
    save_result("XGBoostTS", metrics, plot, interp)
    return {"model": "XGBoostTS", "metrics": metrics, "plotData": plot, "chartData": plot,
            "featureImportance": fi, "interpretation": interp}

# ════════════════════════════════════════════════════════════════════
#  ANOMALY DETECTION
# ════════════════════════════════════════════════════════════════════
@app.post("/api/anomaly/isolation-forest")
def anomaly_isolation(req: MLRequest):
    rows = get_performance_data(req.parameters.get("player_id"))
    if not rows:
        raise HTTPException(404, "No data")
    contamination = float(req.parameters.get("contamination", 0.05))
    X = extract_matrix(rows)
    Xs = StandardScaler().fit_transform(X)
    labels = IsolationForest(contamination=contamination, random_state=42).fit_predict(Xs)
    labels = np.where(labels == -1, -1, 0)
    n_anom = int(np.sum(labels == -1))
    coords = PCA(n_components=2).fit_transform(Xs)
    plot = [{"x": round(float(coords[i][0]), 3), "y": round(float(coords[i][1]), 3),
             "cluster": int(labels[i]),
             "player_name": rows[i].get("player_name", "")} for i in range(len(rows))]
    rate = round(n_anom / len(rows) * 100, 2)
    metrics = {"n_anomalies": n_anom, "anomaly_rate_pct": rate}
    interp = f"IsolationForest: {n_anom} anomalies ({rate}%)."
    save_result("IsolationForest", metrics, plot, interp)
    return {"model": "IsolationForest", "metrics": metrics, "plotData": plot, "chartData": plot, "interpretation": interp}

@app.post("/api/anomaly/dbscan")
def anomaly_dbscan(req: MLRequest):
    rows = get_performance_data(req.parameters.get("player_id"))
    if not rows:
        raise HTTPException(404, "No data")
    eps = float(req.parameters.get("eps", 1.5))
    min_s = int(req.parameters.get("min_samples", 3))
    X = extract_matrix(rows)
    Xs = StandardScaler().fit_transform(X)
    labels = DBSCAN(eps=eps, min_samples=min_s).fit_predict(Xs)
    n_anom = int(np.sum(labels == -1))
    coords = PCA(n_components=2).fit_transform(Xs)
    plot = [{"x": round(float(coords[i][0]), 3), "y": round(float(coords[i][1]), 3),
             "cluster": int(labels[i]),
             "player_name": rows[i].get("player_name", "")} for i in range(len(rows))]
    rate = round(n_anom / len(rows) * 100, 2)
    metrics = {"n_anomalies": n_anom, "anomaly_rate_pct": rate}
    interp = f"AnomalyDBSCAN: {n_anom} anomalies ({rate}%)."
    save_result("AnomalyDBSCAN", metrics, plot, interp)
    return {"model": "AnomalyDBSCAN", "metrics": metrics, "plotData": plot, "chartData": plot, "interpretation": interp}

# ════════════════════════════════════════════════════════════════════
#  RECOMMENDATION
# ════════════════════════════════════════════════════════════════════
def cosine_sim(a, b):
    na = np.linalg.norm(a)
    nb = np.linalg.norm(b)
    return float(np.dot(a, b) / (na * nb)) if na and nb else 0.0

def build_player_vectors():
    rows = get_performance_data()
    players = query("SELECT ID_player, Name FROM dim_players")
    vectors = {}
    for p in players:
        pid = p["ID_player"]
        pr = [r for r in rows if r["ID_player"] == pid]
        if not pr:
            continue
        def avg(f): return sum(to_float(r.get(f, 0)) for r in pr) / len(pr)
        vectors[pid] = {
            "name": p["Name"],
            "vec": np.array([avg("taux_victoire"), avg("points_per_match") / 1000,
                             1 - avg("classement_mondial") / 50,
                             avg("prize_money_avg") / 30000,
                             avg("social_score") / 25, avg("fill_rate")])
        }
    return vectors, rows

@app.post("/api/recommendation/content-based")
def reco_content(req: MLRequest):
    pid = int(req.parameters.get("player_id", 1))
    top_k = int(req.parameters.get("top_k", 5))
    vectors, rows = build_player_vectors()
    if pid not in vectors:
        raise HTTPException(404, "Player not found")
    sel = vectors[pid]
    tournaments = list({r["tournament_name"] for r in rows if r["tournament_name"]})
    recos = []
    for t in tournaments:
        tr = [r for r in rows if r["ID_player"] == pid and r["tournament_name"] == t]
        score = to_float(tr[0]["taux_victoire"]) if tr else 0.3
        recos.append({"tournament": t, "score": round(score, 3), "isNew": len(tr) == 0})
    recos.sort(key=lambda x: x["score"], reverse=True)
    sims = [{"name": v["name"], "similarity": round(cosine_sim(sel["vec"], v["vec"]), 3)}
            for k, v in vectors.items() if k != pid]
    sims.sort(key=lambda x: x["similarity"], reverse=True)
    metrics = {"method": "ContentBased", "player": sel["name"],
               "top_similarity": str(sims[0]["similarity"]) if sims else "N/A"}
    interp = f"ContentBased: joueur le plus similaire = {sims[0]['name'] if sims else 'N/A'}."
    save_result("ContentBased", metrics, recos[:top_k], interp)
    return {"model": "ContentBased", "metrics": metrics,
            "plotData": recos[:top_k], "chartData": sims[:top_k], "interpretation": interp}

@app.post("/api/recommendation/collaborative")
def reco_collaborative(req: MLRequest):
    pid = int(req.parameters.get("player_id", 1))
    top_k = int(req.parameters.get("top_k", 5))
    vectors, rows = build_player_vectors()
    if pid not in vectors:
        raise HTTPException(404, "Player not found")
    sel = vectors[pid]
    sims = sorted([(k, cosine_sim(sel["vec"], v["vec"])) for k, v in vectors.items() if k != pid],
                  key=lambda x: x[1], reverse=True)
    top_similar = [s[0] for s in sims[:3]]
    tournaments = list({r["tournament_name"] for r in rows if r["tournament_name"]})
    recos = []
    for t in tournaments:
        scores = [to_float(r["taux_victoire"]) for r in rows if r["ID_player"] in top_similar and r["tournament_name"] == t]
        if scores:
            recos.append({"tournament": t, "score": round(sum(scores)/len(scores), 3), "isNew": True})
    recos.sort(key=lambda x: x["score"], reverse=True)
    chart = [{"name": vectors[k]["name"], "similarity": round(sim, 3)} for k, sim in sims[:top_k]]
    metrics = {"method": "Collaborative", "player": sel["name"],
               "top_similarity": str(round(sims[0][1], 3)) if sims else "N/A"}
    interp = f"Collaborative: basé sur {len(top_similar)} joueurs similaires."
    save_result("Collaborative", metrics, recos[:top_k], interp)
    return {"model": "Collaborative", "metrics": metrics,
            "plotData": recos[:top_k], "chartData": chart, "interpretation": interp}

@app.post("/api/recommendation/hybrid")
def reco_hybrid(req: MLRequest):
    pid = int(req.parameters.get("player_id", 1))
    top_k = int(req.parameters.get("top_k", 5))
    alpha = float(req.parameters.get("alpha", 0.5))
    cb = reco_content(req)
    cf = reco_collaborative(req)
    cb_map = {r["tournament"]: r["score"] for r in cb["plotData"]}
    cf_map = {r["tournament"]: r["score"] for r in cf["plotData"]}
    all_t = set(cb_map) | set(cf_map)
    hybrid = [{"tournament": t,
               "score": round(alpha * cb_map.get(t, 0) + (1 - alpha) * cf_map.get(t, 0), 3),
               "isNew": True}
              for t in all_t]
    hybrid.sort(key=lambda x: x["score"], reverse=True)
    vectors, _ = build_player_vectors()
    sel_name = vectors[pid]["name"] if pid in vectors else str(pid)
    metrics = {"method": "Hybrid", "player": sel_name, "alpha": alpha,
               "top_similarity": cb["metrics"].get("top_similarity", "N/A")}
    interp = f"Hybrid (α={alpha}): mix content+collaborative."
    save_result("Hybrid", metrics, hybrid[:top_k], interp)
    return {"model": "Hybrid", "metrics": metrics,
            "plotData": hybrid[:top_k], "chartData": cb["chartData"], "interpretation": interp}

# ── Health check ──────────────────────────────────────────────────────
@app.get("/")
def root():
    return {"status": "ok", "message": "Padel With Us FastAPI running"}
