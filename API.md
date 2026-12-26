# API contract
All routes except `/api/health` and `/api/auth/**` require `Authorization: Bearer <JWT>`.

- `GET /api/health` -> `{ "status": "ok" }`
- `POST /api/auth/signup` -> body `{email,password,name}`; returns token + user (FAN)
- `POST /api/auth/login` -> body `{email,password}`; returns token + user
- `GET /api/matches` -> match list
- `GET /api/matches/{id}/balls?since=0` -> ordered balls after sequence
- `GET /api/matches/{id}/scorecard` -> match + full ball feed
- WebSocket `/ws?matchId=demo&since=0` -> `{type:"ball",seq,ball,score}` or `{type:"chat",message}`
- `POST /api/matches/{id}/predictions` -> `{innings,over,bucket}` where bucket is `0-5`, `6-10`, `11+`
- `GET /api/matches/{id}/leaderboard`
- `POST /api/matches/{id}/chat` -> `{text}`; 5 messages/10 seconds; blocked sample terms return HTTP 422
- `GET /api/matches/{id}/chat`
- `POST /api/matches/{id}/ask` -> `{question}`; answer is grounded in stored match feed

The `demo` match is created at startup and a simulator stores a delivery every 3 seconds. WebSocket messages carry increasing sequence numbers. Clients should reconnect and request missed balls using `since`.
