# Local REST API Contract (v3)

- **Base URL:** `http://127.0.0.1:8080/api/v1`
- **Content-Type:** `application/json; charset=utf-8`

---

## Endpoints

| Method & Path | Request Headers / Body | Responses |
| :--- | :--- | :--- |
| `POST /chat/session` | Empty body | `201` `{"sessionId":"..."}` |
| `POST /chat/message` | `X-Session-Id`; `{"question":"constancias"}` | `200` `{"answer":"..."}` · `400` invalid input · `404` unknown/expired session · `415` unsupported media type |
| `POST /chat/end` | `X-Session-Id` | `200` `{"closed":true}` |
| `POST /admin/login` | `{"user":"admin","password":"..."}` | `200` `{"token":"..."}` · `401` invalid credentials |
| `GET /admin/knowledge` | `Authorization: Bearer <token>` | `200` JSON array of knowledge records · `401` unauthorized |
| `POST /admin/knowledge` | Bearer token; `id`, `titulo`, `texto`, `fuente`, `tipo`, `claves` (strings) | `200` `{"saved":true}` · `400` invalid fields/URL · `401` unauthorized |
| `DELETE /admin/knowledge` | Bearer token; `{"id":"demo"}` | `200` `{"deleted":true}` · `404` not found · `401` unauthorized |

---

## Guardrails

- **Rate Limiting:** 60 requests/min per IP on `/api/v1/chat/*` and 20 requests/min per IP on `/api/v1/admin/*` (`429 Too Many Requests`).
- **JWT Lifetime:** Tokens are signed with HS256 using an ephemeral server secret and expire after 30 minutes or upon server restart.
- **Institutional Source Guard:** `fuente` must be a valid HTTPS URL belonging to UADY institutional domains.
