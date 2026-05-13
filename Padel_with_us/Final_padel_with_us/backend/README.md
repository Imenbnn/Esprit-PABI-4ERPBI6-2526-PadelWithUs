# Padel With Us — Backend FastAPI

## Prérequis
- Python 3.10+
- XAMPP (MySQL démarré)
- Base `bdd_padel` importée dans phpMyAdmin

## Lancer le backend

### Option simple (Windows) :
Double-clique sur `start.bat`

### Option manuelle :
```bash
pip install -r requirements.txt
uvicorn main:app --host 0.0.0.0 --port 8000 --reload
```

## Endpoints disponibles
| Méthode | URL | Description |
|---------|-----|-------------|
| GET | /api/players | Liste des joueurs |
| GET | /api/performance | Données de performance |
| GET | /api/tournaments | Tournois |
| GET | /api/equipement | Équipements |
| GET | /api/budget | Budget |
| GET | /api/sponsors | Sponsors |
| GET | /api/history | Historique ML |
| POST | /api/clustering/kmeans | KMeans |
| POST | /api/clustering/dbscan | DBSCAN |
| POST | /api/clustering/hierarchical | Hiérarchique |
| POST | /api/classification/logistic | Régression logistique |
| POST | /api/classification/random-forest | Random Forest Classification |
| POST | /api/regression/ridge | Ridge |
| POST | /api/regression/random-forest | Random Forest Régression |
| POST | /api/timeseries/arima | ARIMA |
| POST | /api/timeseries/prophet | Prophet |
| POST | /api/timeseries/xgboost | XGBoost TS |
| POST | /api/anomaly/isolation-forest | Isolation Forest |
| POST | /api/anomaly/dbscan | DBSCAN Anomalie |
| POST | /api/recommendation/content-based | Content-Based |
| POST | /api/recommendation/collaborative | Collaborative |
| POST | /api/recommendation/hybrid | Hybride |

## Test rapide
Ouvre http://localhost:8000 dans ton navigateur.
Tu dois voir : `{"status":"ok","message":"Padel With Us FastAPI running"}`

Documentation interactive : http://localhost:8000/docs
