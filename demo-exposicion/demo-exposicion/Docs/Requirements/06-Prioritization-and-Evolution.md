# 6. Requirements Prioritization & Evolution

## 6.1 Prioritization Method (Importance vs. Feasibility Matrix)

All 16 Functional Requirements (`FR01`-`FR16`) and 14 Non-Functional Requirements (`NFR01`-`NFR14`) were evaluated using an **Importance vs. Feasibility Matrix**:

- **Importance:** *High* if essential for academic orientation, user privacy, or core backend architecture; *Medium* if supporting administrative workflows or UX presentation; *Low* if supporting auxiliary process automation.
- **Feasibility:** *High* if directly implementable with Java 17 and local tools; *Conditional* if dependent on verified faculty documents, institutional contacts, or production deployment infrastructure.

| Requirement Group | Importance | Feasibility | Rationale |
| :--- | :---: | :---: | :--- |
| `FR01`, `FR05`-`FR07`, `FR09`, `FR13` | High | High | Core anonymous session lifecycle, domain guardrails, auth, and API contract. |
| `FR02`-`FR04`, `FR12` | High | Conditional | Retrieval pipeline, local LLM adapter, fallback routing, and live indexing. |
| `FR08`, `FR10`-`FR11`, `FR14`-`FR16` | Medium | Conditional | Admin CRUD views, formatted responses, and official faculty content. |
| `NFR01`-`NFR02`, `NFR04`-`NFR06`, `NFR08`-`NFR10`, `NFR14` | High | Conditional | Latency, concurrency, security, grounding, uptime, and responsive UI. |
| `NFR03`, `NFR07`, `NFR12`-`NFR13` | Medium | High | Per-IP rate limiting, clean OOP/SOLID layers, portability, and clarity. |
| `NFR11` | Low (initial) | High | Automated GitHub Actions CI configured early to protect every commit. |

---

## 6.2 Value Proposition & Scope Consolidation

Compared to static faculty web pages or rigid button-based bots, **FMAT-Bot** combines natural-language queries, source-grounded answers with fallback routing to *Control Escolar* / *Secretaría Académica*, and strict privacy by design (zero student login, zero permanent chat logs, 30-minute memory purge). Early ideas such as student-ID login, permanent chat storage, and support ticket generation were explicitly discarded to keep the scope coherent.

---

## 6.3 Delivery 2 Refinements

Delivery 2 preserves all 30 original requirement IDs and priorities while refining verifiable acceptance criteria for the first working MVC web prototype. Input size bounds (1,000 characters / 4,000 bytes) were enforced at the controller layer.

| Requirement | Refined Acceptance Criterion (Delivery 2) | Status |
| :--- | :--- | :--- |
| `FR01` | Expire sessions at 30 minutes of inactivity; support explicit close; `pagehide` tab-close signal as best effort. | Partial |
| `FR03` | Keyword intent matching across three core demo topics (`constancias`, graduation, scholarships). | Partial |
| `FR04`, `FR05`, `FR16` | Return deterministic fallback guidance when no intent matches or query is out of scope. | Partial |
| `FR06`, `FR07` | Random UUID anonymous session, in-memory history, zero disk persistence. | Implemented |
| `FR08` | Visible privacy and anonymity notice in the chat UI (`index.html`). | Implemented |
| `FR13` | HTTP endpoints with `X-Session-Id` returning `201`, `200`, `400`, `404`; full JSON body scheduled for Delivery 3. | Partial |
| `NFR06` | Safe DOM rendering via `textContent` (prevents XSS) and bounded request size. | Partial |
| `NFR11` | Automated domain + HTTP integration tests and GitHub Actions CI workflow. | Partial |

---

## 6.4 Delivery 3 Final Verification Summary

Delivery 3 retains all 16 Functional Requirements and 14 Non-Functional Requirements without dropping unimplemented production-only items (such as vector embeddings, automatic PDF text extraction, Docker packaging, and production HTTPS). Every requirement ID is traced to its final Java classes, automated tests, and verification status in [Verification-Matrix-v3.md](../Design/Verification-Matrix-v3.md).
