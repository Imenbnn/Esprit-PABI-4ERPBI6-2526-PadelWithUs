# 🎾 Padel Analytics Platform

An end-to-end **data analytics & full-stack platform** for padel sports, combining:

- ETL pipelines (Talend)
- Data Warehouse & BI dashboards (Power BI)
- Machine Learning models (Python)
- Full-stack web application (React + FastAPI)

---

## 📌 Project Overview

This project aims to analyze padel match data, extract insights, and build intelligent systems for:

- Player performance analysis
- Tournament analytics
- Match prediction
- Player clustering & recommendations
- Business intelligence dashboards

---

## 🧱 Project Architecture


Padel_Analytics_Project/
│
├── talend/ # ETL pipelines (Data integration)
├── data/ # Raw & processed datasets
├── notebooks/ # Machine Learning & analysis
├── powerbi/ # Dashboard (.pbix)
├── DAX.docx/ # Documentation (DAX, reports)
│
├── frontend/ # React + Vite application
└── backend/ # FastAPI + MySQL API


---

## 🔄 1. ETL Layer (Talend)

- Data extraction from raw sources
- Data cleaning and transformation
- Loading into Data Warehouse (staging + dimensional model)

📌 Tools:
- Talend Open Studio
- MySQL

---

## 📊 2. Business Intelligence (Power BI)

Interactive dashboards including:

- KPI monitoring (matches, players, tournaments)
- Geographic analysis
- Court usage & performance trends
- Audience & ranking insights

📁 File:
- `PadelAnalyticsFL.pbix`

---

## 🤖 3. Machine Learning

Models implemented:

- Player clustering (K-Means)
- Time series forecasting
- Recommendation system
- Match classification

📁 Folder:
- `notebooks/`

📌 Libraries:
- Pandas
- Scikit-learn
- NumPy

---

## 🌐 4. Full-Stack Web Application

### Backend (FastAPI)
- REST API
- MySQL integration
- ML model integration

Run backend:
```bash
cd backend
pip install -r requirements.txt
uvicorn main:app --reload

API:

http://localhost:8000
Frontend (React)
Dashboard UI
Authentication (demo)
KPIs visualization
Role-based access

Run frontend:

cd frontend
npm install
npm run dev

App:

http://localhost:5173
🔐 Authentication

Roles:
Federation
Finance
Marketing
Organisation

📦 Tech Stack
Data Engineering
Talend
MySQL
Data Science
Python
Pandas, Scikit-learn
BI
Power BI
Web
React 
FastAPI
Tailwind CSS
📈 Key Features

✔ End-to-end data pipeline
✔ Interactive BI dashboards
✔ Machine learning predictions
✔ Player clustering & recommendation
✔ Full-stack web platform



🚀 Project Status

✔ ETL pipeline completed
✔ Data warehouse built
✔ ML models developed
✔ Dashboard created
✔ Web application functional