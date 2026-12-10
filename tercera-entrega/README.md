# FMAT UADY Virtual Assistant (FMAT-Bot) — Final Delivery

[![Status](https://img.shields.io/badge/Project%20Status-Delivery%203%3A%20Final%20Project-brightgreen.svg)]()
[![Java](https://img.shields.io/badge/Java-17-blue.svg)](src/README.md)
[![Architecture](https://img.shields.io/badge/Architecture-Full%20MVC%20%2B%20Repository-blueviolet.svg)](Docs/Design/README.md)
[![Tests](https://img.shields.io/badge/Automated%20Checks-Domain%20%7C%206%20HTTP%20%7C%2021%20Final-success.svg)](Docs/Deliverables/Test-Results-v3.txt)
[![License: MIT](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

An institutional conversational assistant designed to centralize and automate student inquiries and academic procedures for the Faculty of Mathematics (FMAT) at Universidad Autónoma de Yucatán (UADY). This final delivery preserves the full evolution from Deliveries 1 and 2 and completes the local Java 17 MVC architecture with a JSON REST API, JWT-protected admin dashboard, persistent knowledge repository, source-backed retrieval, per-IP rate limiting, optional local LLM adapter via Ollama, and automated verification tests.

---

## Deliverables & Presentation Videos

The requirements, architectural evolution, UML/MVC diagrams, and live system demonstrations are presented in the videos below.

| # | Deliverable | Branch | Status | Video Link |
| :-: | :--- | :---: | :---: | :--- |
| 1 | Delivery 1: Requirements & OOP Design (Max. 5 min) | `primera-entrega` | Completed | [Watch Delivery 1 Video](https://canva.link/sq8vxoj7gi1wfud) |
| 2 | Delivery 2: MVC Architecture & Web Prototype (Max. 5 min) | `segunda-entrega` | Completed | `[INSERT DELIVERY 2 VIDEO LINK HERE]` |
| 3 | Delivery 3: Final Project & Live Demo in English (Max. 10 min) | `tercera-entrega` / `main` | Completed | `[INSERT DELIVERY 3 VIDEO LINK HERE]` |

---

## Development Team

| Name | Role | Responsibilities | Email |
| :--- | :--- | :--- | :--- |
| **Angel Eduardo Morales Ruiz** | Scrum Master | Sprint planning, process tracking, requirements coordination, meeting minutes, rubric verification, and repository governance. | `a25216432@alumnos.uady.mx` |
| **Melchor Emmanuel Ya Pérez** | UI/UX Designer | Responsive chat & admin UI design (`index.html`, `admin.html`), user stories, use case diagrams, and usability validation. | `a25216423@alumnos.uady.mx` |
| **Fernando Gael Ramos Barabato** | Backend & Frontend Developer | Java 17 MVC architecture, domain model, REST controllers, services, JWT auth, repository persistence, frontend integration, and automated tests. | `a25216434@alumnos.uady.mx` |

---

## Evaluation Checklist & Evidence (Third / Final Delivery)

Rubric spreadsheets: [Delivery 1](Docs/Deliverables/Checklist-Delivery-1.xlsx) · [Delivery 2](Docs/Deliverables/Checklist-Delivery-2.xlsx) · [Delivery 3](Docs/Deliverables/Checklist-Delivery-3.xlsx)
Previous delivery READMEs: [Delivery 1](Docs/Deliverables/README-Delivery-1.md) · [Delivery 2](Docs/Deliverables/README-Delivery-2.md)

| Category | Indicator | Checklist Instructions / Criteria | Evidence |
| :--- | :--- | :--- | :--- |
| **Product** | Product Evolution | Summary of key changes completed across the first, second, and third (final) deliveries with supporting evidence. | [Delivery-3-Evolution.md](Docs/Evolution/Delivery-3-Evolution.md) · [Delivery-2-Evolution.md](Docs/Evolution/Delivery-2-Evolution.md) |
| **Requirements** | Requirements Evolution | Final, organized set of Functional (`FR01`-`FR16`) and Non-Functional (`NFR01`-`NFR14`) Requirements aligned with user needs, priorities, and implementation. | [04-Functional-Requirements.md](Docs/Requirements/04-Functional-Requirements.md) · [05-Non-Functional-Requirements.md](Docs/Requirements/05-Non-Functional-Requirements.md) · [06-Prioritization-and-Evolution.md](Docs/Requirements/06-Prioritization-and-Evolution.md) |
| **Requirements** | Artifact Refinement | Final user stories, use cases with exceptions and acceptance criteria, summary diagrams, and HTTP API contract showing clear evolution. | [User-Stories.md](Docs/User-Stories/User-Stories.md) · [Use-Case.md](Docs/Use-Case-Specifications/Use-Case.md) · [Use-Case-Evolution.md](Docs/Use-Case-Specifications/Use-Case-Evolution.md) · [SVG Diagram](Docs/Use-Case-Specifications/use-case-diagram.svg) · [API-Contract.md](Docs/Design/API-Contract.md) |
| **Design** | Abstraction Process | Final Class Diagram with clearer relationships and an explanation of major design iterations across Deliveries 1, 2, and 3. | [Class-Diagram-v3.md](Docs/Design/Class-Diagram-v3.md) (history: [v1](Docs/Design/Class-Diagram-v1.md), [v2](Docs/Design/Class-Diagram-v2.md), [Original PDF](Docs/Design/Original-Class-Diagram.pdf)) |
| **Design** | FR/NFR Verification | Verification method and artifacts confirming traceability across requirements, design, implementation, and tests. | [Verification-Matrix-v3.md](Docs/Design/Verification-Matrix-v3.md) · [Test-Results-v3.txt](Docs/Deliverables/Test-Results-v3.txt) · [Tests](src/test/java/fmatbot/) |
| **Design** | Full Use of MVC | Complete MVC implementation covering Model, View, Controller, Service, and Data Access (`KnowledgeRepository`). | [Design Overview](Docs/Design/README.md) · [model/](src/main/java/fmatbot/model/) · [controller/](src/main/java/fmatbot/controller/) · [service/](src/main/java/fmatbot/service/) · [repository/](src/main/java/fmatbot/repository/) · [views/](src/main/resources/view/) |
| **Process** | Process Description | Explicit sprint evidence covering sprint duration, planning, activities, owners, roles, and deliverables. | [Sprint-3.md](Docs/Process/Sprint-3.md) · [Sprint-2.md](Docs/Process/Sprint-2.md) · [Process Overview](Docs/Process/README.md) |
| **Process** | Process Management | Monitoring/tracking logs and meeting minutes documenting agreements, conflict resolution, tasks, owners, and deadlines. | [Sprint-3.md](Docs/Process/Sprint-3.md) · [Sprint-2-Tracking.md](Docs/Process/Sprint-2-Tracking.md) · [Meeting-Minutes-2026-09-29.md](Docs/Process/Meeting-Minutes-2026-09-29.md) |
| **Process** | Individual Contribution Metric | Objective 100% split per delivery plus cumulative individual contribution table across the whole project. | [Contributions-v3-Cumulative.md](Docs/Process/Contributions-v3-Cumulative.md) (history: [v1](Docs/Process/Contributions-v1.md), [v2](Docs/Process/Contributions-v2.md)) |
| **Process** | Repository Organization & Docs | One branch per delivery, clean directory layout, complete Markdown docs, test automation, and CI pipeline. | [src/README.md](src/README.md) · [scripts/test.sh](scripts/test.sh) · [CI Workflow](.github/workflows/ci.yml) |
| **Presentation** | Format, Pace & English Language | Clear transition across deliveries, focus on final results, live demo, fluent Software Engineering English, max 10 minutes. | Delivery 3 Video Link above |
| **Reflection** | Competencies | Explanation of how generic and specific competencies were promoted through concrete project activities. | [Final-Reflection.md](Docs/Deliverables/Final-Reflection.md) |
| **Reflection** | Course Improvement Areas | Constructive critique of the course with specific activities to improve and concrete alternative proposals. | [Final-Reflection.md](Docs/Deliverables/Final-Reflection.md) |

---

## Key Features Implemented

- **Anonymous Ephemeral Chat (`http://127.0.0.1:8080`):** Temporary UUID sessions stored strictly in memory with automatic 30-minute inactivity expiration and explicit session close.
- **Knowledge Base Admin Panel (`http://127.0.0.1:8080/admin`):** Protected by HS256 JWT authentication; supports creating, listing, updating, and deleting official documents and intents with live updates (no restart required).
- **Source-Backed Retrieval & Fallback:** Matches queries against verified entries, displays institutional HTTPS source links, and falls back gracefully when no verified answer exists.
- **Security & Guardrails:** Per-IP rate limiting (60 req/min chat, 20 req/min admin), strict JSON parsing, UADY HTTPS URL validation, and zero conversation persistence on disk.
- **Optional Local LLM Adapter:** Supports Ollama (`FMAT_OLLAMA_MODEL`) for grounded excerpt extraction with automatic fallback to lexical retrieval if Ollama is offline.

---

## Build, Test, and Run (Java 17)

No external dependencies or Maven installation are required. From the repository root in PowerShell:

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem src/main/java, src/test/java -Recurse -Filter *.java | ForEach-Object FullName
javac -encoding UTF-8 -d out $files
java -cp out fmatbot.PruebaDominio
java -cp out fmatbot.PruebaIntegracion
java -cp out fmatbot.PruebaFinal
$env:FMAT_ADMIN_USER = "admin"
$env:FMAT_ADMIN_PASSWORD = Read-Host "Enter a local admin password (min. 12 characters)"
java -cp out fmatbot.App
```

On Linux/macOS:

```bash
sh scripts/test.sh
export FMAT_ADMIN_USER="admin"
export FMAT_ADMIN_PASSWORD="your-local-password-12chars"
java -cp out fmatbot.App
```

Open `http://127.0.0.1:8080` (student chat) and `http://127.0.0.1:8080/admin` (admin panel). The local knowledge file (`data/knowledge.properties`) starts empty intentionally so administrators can register verified public FMAT documents via the admin interface.

---

## Repository Structure

```text
.
├── .github/workflows/ci.yml
├── Docs/
│   ├── Deliverables/
│   │   ├── Checklist-Delivery-1.xlsx
│   │   ├── Checklist-Delivery-2.xlsx
│   │   ├── Checklist-Delivery-3.xlsx
│   │   ├── Competencies-v2.md
│   │   ├── Final-Reflection.md
│   │   ├── README-Delivery-1.md
│   │   ├── README-Delivery-2.md
│   │   ├── Test-Results-v2.txt
│   │   └── Test-Results-v3.txt
│   ├── Design/
│   │   ├── API-Contract.md
│   │   ├── Class-Diagram-v1.md
│   │   ├── Class-Diagram-v2.md
│   │   ├── Class-Diagram-v3.md
│   │   ├── Original-Class-Diagram.pdf
│   │   ├── README.md
│   │   ├── Traceability-v2.md
│   │   └── Verification-Matrix-v3.md
│   ├── Evolution/
│   │   ├── Delivery-2-Evolution.md
│   │   └── Delivery-3-Evolution.md
│   ├── Process/
│   │   ├── Backlog.md
│   │   ├── Contributions-v1.md
│   │   ├── Contributions-v2.md
│   │   ├── Contributions-v3-Cumulative.md
│   │   ├── Meeting-Minutes-2026-09-29.md
│   │   ├── README.md
│   │   ├── Sprint-2-Tracking.md
│   │   ├── Sprint-2.md
│   │   └── Sprint-3.md
│   ├── Requirements/
│   │   ├── Sources/requisitos-finales.pdf
│   │   ├── 01-Introduction.md
│   │   ├── 02-overall-description.md
│   │   ├── 03-Interface.md
│   │   ├── 04-Functional-Requirements.md
│   │   ├── 05-Non-Functional-Requirements.md
│   │   ├── 06-Prioritization-and-Evolution.md
│   │   ├── README.md
│   │   └── Video-Explanation.md
│   ├── Use-Case-Specifications/
│   │   ├── Use-Case-Evolution.md
│   │   ├── Use-Case.md
│   │   ├── use-case-diagram.dot
│   │   └── use-case-diagram.svg
│   └── User-Stories/
│       └── User-Stories.md
├── scripts/test.sh
├── src/
│   ├── main/java/fmatbot/ (App.java, controller/, model/, repository/, service/, util/)
│   ├── main/resources/view/ (index.html, admin.html)
│   ├── test/java/fmatbot/ (PruebaDominio.java, PruebaIntegracion.java, PruebaFinal.java)
│   └── README.md
├── .gitignore
├── LICENSE
└── README.md
```
