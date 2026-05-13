# Final_padel_with_us

Full-stack application — *Where every match meets data*.

## Structure

```
Final_padel_with_us/
├── frontend/   # React + Vite + Tailwind dashboard
└── backend/    # FastAPI + MySQL API
```

## Run the backend

```bash
cd backend
pip install -r requirements.txt
uvicorn main:app --reload
```

API available at http://localhost:8000

## Run the frontend

```bash
cd frontend
npm install        # or bun install
npm run dev
```

App available at http://localhost:5173

## What's included

- **Welcome page** — branded landing in English with hero, features, and working CTAs.
- **Login** — pick a role (Federation / Finance / Marketing / Organisation).
- **Dashboard** — KPIs, tournament calendar, geographic distribution, court occupancy, etc.
- **AI & insights** — clustering, forecasting, classification, anomaly detection, recommendations.
- **Sign-out** button in the sidebar (top-left user card).

## Notes

- Auth is local-only demo (stored in `localStorage`).
- Both `Sign in` and `Enter the dashboard` buttons route to `/login`.
- The previous broken logo import (`.jpeg` vs `.png`) has been fixed.
