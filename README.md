# ABC College AI Chatbot

Java full-stack college chatbot starter. The React landing page includes a responsive AI chat widget, quick replies, contextual demo responses, typing state, and polished blue/orange UI.

## Run the frontend

```powershell
cd frontend
npm install
npm run dev
```

## Run the backend

```powershell
cd backend
mvn spring-boot:run
```

The API starts at `http://localhost:8080/api` with H2 in-memory data for local development. Use `-Dspring.profiles.active=mysql` and set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` to use MySQL.

Useful endpoints: `GET /api/courses`, `GET /api/faqs`, `GET /api/placements`, `POST /api/chat`, `POST /api/auth/register`, and `POST /api/auth/login`.
