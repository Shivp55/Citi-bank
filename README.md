# CitiBank Demo (JSP/Servlet)

A clean, deployable JSP/Servlet demo with Maven + Tomcat 9 + PostgreSQL.

## Quick start (local)

```bash
mvn clean package
docker build -t citibank .
docker run -p 8080:8080   -e JDBC_URL="jdbc:postgresql://HOST:5432/DB"   -e DB_USER="USER"   -e DB_PASSWORD="PASS"   citibank
```

Open http://localhost:8080

## Database schema (PostgreSQL)

See `db/schema.sql`. Apply it to your database.

## Deploy free (Render)

1. Push this repo to GitHub.
2. Create a new **Web Service** on Render using **Docker**.
3. Add env vars: `JDBC_URL`, `DB_USER`, `DB_PASSWORD`.
4. Deploy. Done.

## Deploy free (Cloud Run)

```bash
gcloud builds submit --tag gcr.io/PROJECT_ID/citibank:1.0.0
gcloud run deploy citibank --image gcr.io/PROJECT_ID/citibank:1.0.0   --platform managed --region us-central1 --allow-unauthenticated   --set-env-vars JDBC_URL=...,DB_USER=...,DB_PASSWORD=...
```

## Notes

- This demo stores passwords in plaintext for simplicity. For production, use BCrypt.
- The app uses env vars for DB config.


---

## One-file deploys

### Render (free)
- In Render, click **Blueprints → New Blueprint** and select your repo root containing `render.yaml`.
- Set env vars `JDBC_URL`, `DB_USER`, `DB_PASSWORD` during creation.
- Instance type: **Free**.

### Cloud Run (free usage)
- Create a GCP project and enable Cloud Run + Cloud Build.
- Option A: Use the commands in this README.
- Option B: Use the provided GitHub Action `.github/workflows/deploy-cloudrun.yml`.
  - Set repository secrets: `GCP_PROJECT_ID`, `GCP_REGION`, `GCP_WORKLOAD_ID_PROVIDER`, `GCP_SERVICE_ACCOUNT`, `JDBC_URL`, `DB_USER`, `DB_PASSWORD`.
  - Run the workflow from the Actions tab.
# Citi-bank
