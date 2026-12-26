# Krikbuzz Live — Full Stack Developer project

A Java 17 / Spring Boot + React + PostgreSQL real-time cricket demo implementing the supplied API contract as a runnable starting project.

## Included
- JWT signup/login; FAN and ADMIN role claims; server-side role identity.
- Persistent match, ball, prediction and chat entities.
- Always-live `demo` simulator (one stored ball every 3 seconds), increasing sequence numbers, score calculation and WebSocket fan-out.
- Reconnect replay API (`GET /api/matches/{id}/balls?since=...`).
- One prediction per user/innings/over, lock when the over begins, bucket scoring (10 exact / 3 adjacent / 0 otherwise) and leaderboard endpoint.
- Chat history, 5 messages per 10 seconds per user and HTTP 422 moderation response.
- Grounded Ask-the-match responses that explicitly refuse unsupported batter-level stats.
- Responsive React UI with score, feed, predictions, leaderboard, chat and Ask the match.

## Requirements
Java 17+, Maven 3.9+, Node 20+, PostgreSQL 15+.

## Run locally
1. Create database: `CREATE DATABASE krikbuzz;`
2. Configure environment variables from `backend/.env.example` (or edit `backend/src/main/resources/application.yml`). Never commit real passwords/API keys.
3. In terminal 1: `cd backend && mvn spring-boot:run`
4. In terminal 2: `cd frontend && npm install && npm run dev`
5. Open `http://localhost:5173`, create a FAN account. Demo match is `demo`.
6. Default local admin seed: `admin@krikbuzz.local` / `ChangeMe123!`. Change this immediately via `ADMIN_EMAIL` and `ADMIN_PASSWORD` environment variables before any shared deployment.

## Test/build
- Backend: `cd backend && mvn test`
- Frontend: `cd frontend && npm run build`

## Important status / work still required before claiming production-ready
This is a prepared runnable baseline, not a verified production deployment. Run the commands above on a laptop and fix any environment-specific errors. The evaluation asks for a 50-client under-1-second load test, reconnect replay proof, complete contract/unit tests, robust AI provider integration (Gemini API currently not wired; Ask endpoint uses deterministic grounded answers), production-grade moderation, admin-only match simulation controls, prediction locking/scoring edge-case tests, and deployment/live URL. The demo feed has team totals but no batter identity, so it correctly cannot name an individual top scorer. Replace sample moderation terms with a proper moderation provider and add real match/player data before final judging. Do not submit API keys or default admin credentials.

## Architecture
Browser (React) -> REST API (Spring Boot) -> PostgreSQL. Browser -> `/ws` WebSocket hub for fan-out. Scheduled demo simulator -> persisted delivery -> WebSocket broadcast. Reconnect reads the persisted delivery log by sequence number.
