# FMAT UADY Virtual Assistant (FMAT-Bot) — Second Delivery

[![Status](https://img.shields.io/badge/Project%20Status-Delivery%202%3A%20MVC%20Web%20Prototype-yellow.svg)]()
[![Java](https://img.shields.io/badge/Java-17-blue.svg)](../../src/README.md)
[![Architecture](https://img.shields.io/badge/Architecture-MVC-blueviolet.svg)](../Design/README.md)
[![License: MIT](https://img.shields.io/badge/License-MIT-green.svg)](../../LICENSE)

Second iteration of **FMAT-Bot** for the Faculty of Mathematics (FMAT - UADY). This delivery refactors the initial domain classes into a local Java 17 web prototype structured with the Model-View-Controller (MVC) pattern, preserving all 16 Functional Requirements and 14 Non-Functional Requirements.

---

## Deliverables & Presentation Videos

The updated requirements, use cases, MVC class diagram, and live web prototype are presented in the video below.

| # | Deliverable | Branch | Status | Video Link |
| :-: | :--- | :---: | :---: | :--- |
| 1 | Delivery 1: Requirements & OOP Design (Max. 5 min) | `primera-entrega` | Completed | [Watch Delivery 1 Video](https://canva.link/sq8vxoj7gi1wfud) |
| 2 | Delivery 2: MVC Architecture & Web Prototype (Max. 5 min) | `segunda-entrega` | Completed | `[INSERT DELIVERY 2 VIDEO LINK HERE]` |

---

## Development Team

| Name | Role | Responsibilities | Email |
| :--- | :--- | :--- | :--- |
| **Angel Eduardo Morales Ruiz** | Scrum Master | Sprint planning, process tracking, requirements coordination, meeting minutes, rubric verification, and repository governance. | `a25216432@alumnos.uady.mx` |
| **Melchor Emmanuel Ya Pérez** | UI/UX Designer | Responsive chat & admin UI design (`index.html`, `admin.html`), user stories, use case diagrams, and usability validation. | `a25216423@alumnos.uady.mx` |
| **Fernando Gael Ramos Barabato** | Backend & Frontend Developer | Java 17 MVC architecture, domain model, REST controllers, services, JWT auth, repository persistence, frontend integration, and automated tests. | `a25216434@alumnos.uady.mx` |

---

## Evaluation Checklist & Evidence (Delivery 2)

Rubric workbook: [Docs/Deliverables/Checklist-Delivery-2.xlsx](../Deliverables/Checklist-Delivery-2.xlsx)

| Category | Indicator | Checklist Instructions / Criteria | Evidence |
| :--- | :--- | :--- | :--- |
| **Product** | Product Evolution | Summary of significant product changes completed between Delivery 1 and Delivery 2 with supporting evidence. | [Delivery-2-Evolution.md](../Evolution/Delivery-2-Evolution.md) |
| **Requirements** | Requirements Evolution | Better-defined, organized FR and NFR aligned with user needs and main product goals. | [06-Prioritization-and-Evolution.md](../Requirements/06-Prioritization-and-Evolution.md) · [FR](../Requirements/04-Functional-Requirements.md) · [NFR](../Requirements/05-Non-Functional-Requirements.md) |
| **Requirements** | Artifact Refinement | Refined use cases and user stories with exceptions, acceptance criteria, and summary diagram showing changes from Delivery 1. | [Use-Case-Evolution.md](../Use-Case-Specifications/Use-Case-Evolution.md) · [Use-Case.md](../Use-Case-Specifications/Use-Case.md) · [User-Stories.md](../User-Stories/User-Stories.md) · [SVG Diagram](../Use-Case-Specifications/use-case-diagram.svg) |
| **Design** | Abstraction Process | Iterated Class Diagram with clearer relationships and better-defined classes compared to Delivery 1. | [Class-Diagram-v2.md](../Design/Class-Diagram-v2.md) (previous: [v1](../Design/Class-Diagram-v1.md)) |
| **Design** | FR/NFR Traceability | Artifacts mapping requirements to design classes for verification between requirements and design. | [Traceability-v2.md](../Design/Traceability-v2.md) |
| **Design** | Use of MVC | Clear implementation of Model, View, Controller, and Service packages. | [Design Overview](../Design/README.md) · [model/](../../src/main/java/fmatbot/model/) · [controller/](../../src/main/java/fmatbot/controller/) · [service/](../../src/main/java/fmatbot/service/) · [index.html](../../src/main/resources/view/index.html) |
| **Process** | Process Description | Explicit sprint evidence: sprint length, planning, activities, owners, roles, and deliverables. | [Sprint-2.md](../Process/Sprint-2.md) · [Process Overview](../Process/README.md) |
| **Process** | Process Management | Tracking activities and meeting minutes showing agreements, conflict resolution, tasks, owners, and deadlines. | [Sprint-2-Tracking.md](../Process/Sprint-2-Tracking.md) · [Meeting-Minutes-2026-09-29.md](../Process/Meeting-Minutes-2026-09-29.md) |
| **Process** | Individual Contribution Metric | Objective 100% split per delivery traceable to repository artifacts, noting adjustments from Delivery 1. | [Contributions-v2.md](../Process/Contributions-v2.md) (previous: [v1](../Process/Contributions-v1.md)) |
| **Process** | Repository Organization & Docs | Dedicated `segunda-entrega` branch, clean structure, Markdown docs, test logs, and CI workflow. | [Test-Results-v2.txt](../Deliverables/Test-Results-v2.txt) · [scripts/test.sh](../../scripts/test.sh) · [CI Workflow](../../.github/workflows/ci.yml) |
| **Presentation** | Format, Pace & Language | Balanced visuals, clean audio, logical flow, proper Software Engineering terminology, max 5 minutes. | Delivery 2 Video Link above |
| **Competencies** | Generic & Specific Competencies | Arguments explaining how generic and specific competencies are fostered through concrete project activities. | [Competencies-v2.md](../Deliverables/Competencies-v2.md) |

---

## Build, Test, and Run (Java 17)

No external dependencies required. From the repository root in PowerShell:

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem src/main/java, src/test/java -Recurse -Filter *.java | ForEach-Object FullName
javac -encoding UTF-8 -d out $files
java -cp out fmatbot.PruebaDominio
java -cp out fmatbot.PruebaIntegracion
java -cp out fmatbot.App
```

On Linux/macOS:

```bash
sh scripts/test.sh
java -cp out fmatbot.App
```

Open `http://127.0.0.1:8080` in your browser.

---

## Repository Structure

```text
.
├── .github/workflows/ci.yml
├── Docs/
│   ├── Deliverables/
│   │   ├── Checklist-Delivery-1.xlsx
│   │   ├── Checklist-Delivery-2.xlsx
│   │   ├── Competencies-v2.md
│   │   ├── README-Delivery-1.md
│   │   └── Test-Results-v2.txt
│   ├── Design/
│   │   ├── Class-Diagram-v1.md
│   │   ├── Class-Diagram-v2.md
│   │   ├── Original-Class-Diagram.pdf
│   │   ├── README.md
│   │   └── Traceability-v2.md
│   ├── Evolution/
│   │   └── Delivery-2-Evolution.md
│   ├── Process/
│   │   ├── Backlog.md
│   │   ├── Contributions-v1.md
│   │   ├── Contributions-v2.md
│   │   ├── Meeting-Minutes-2026-09-29.md
│   │   ├── README.md
│   │   ├── Sprint-2-Tracking.md
│   │   └── Sprint-2.md
│   ├── Requirements/
│   ├── Use-Case-Specifications/
│   └── User-Stories/
├── scripts/test.sh
├── src/
│   ├── main/java/fmatbot/ (App.java, controller/, model/, service/)
│   ├── main/resources/view/index.html
│   ├── test/java/fmatbot/ (PruebaDominio.java, PruebaIntegracion.java)
│   └── README.md
├── .gitignore
├── LICENSE
└── README.md
```
