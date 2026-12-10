# FMAT UADY Virtual Assistant (FMAT-Bot) — First Delivery

[![Status](https://img.shields.io/badge/Project%20Status-Delivery%201%3A%20Requirements%20%26%20Design-orange.svg)]()
[![Java](https://img.shields.io/badge/Java-17-blue.svg)](../../src/README.md)
[![Docs](https://img.shields.io/badge/Docs-Requirements%20Specification-informational.svg)](../Requirements/README.md)
[![License: MIT](https://img.shields.io/badge/License-MIT-green.svg)](../../LICENSE)

An institutional conversational assistant designed to centralize and streamline student inquiries and academic procedures for the Faculty of Mathematics (FMAT) at Universidad Autónoma de Yucatán (UADY).

---

## Deliverables & Presentation Video

The requirements specification, user stories, use case diagram, and initial class diagram are presented in the video below.

| # | Deliverable | Branch | Status | Video Link |
| :-: | :--- | :---: | :---: | :--- |
| 1 | Delivery 1: Requirements & OOP Design (Max. 5 min) | `primera-entrega` | Completed | [Watch Delivery 1 Video](https://canva.link/sq8vxoj7gi1wfud) |

---

## Development Team

| Name | Role | Responsibilities | Email |
| :--- | :--- | :--- | :--- |
| **Angel Eduardo Morales Ruiz** | Scrum Master | Sprint planning, process tracking, requirements coordination, meeting minutes, rubric verification, and repository governance. | `a25216432@alumnos.uady.mx` |
| **Melchor Emmanuel Ya Pérez** | UI/UX Designer | Responsive chat & admin UI design (`index.html`, `admin.html`), user stories, use case diagrams, and usability validation. | `a25216423@alumnos.uady.mx` |
| **Fernando Gael Ramos Barabato** | Backend & Frontend Developer | Java 17 MVC architecture, domain model, REST controllers, services, JWT auth, repository persistence, frontend integration, and automated tests. | `a25216434@alumnos.uady.mx` |

---

## Evaluation Checklist & Evidence (Delivery 1)

Rubric workbook: [Docs/Deliverables/Checklist-Delivery-1.xlsx](../Deliverables/Checklist-Delivery-1.xlsx)

| Category | Indicator | Checklist Instructions / Criteria | Evidence |
| :--- | :--- | :--- | :--- |
| **Product** | Product Description | Clear, specific product objective with defined scope and limitations. | [01-Introduction.md](../Requirements/01-Introduction.md) · [02-overall-description.md](../Requirements/02-overall-description.md) |
| **Product** | Users / Clients | Clear identification of primary, secondary, and potential users with user profiles. | [01-Introduction.md](../Requirements/01-Introduction.md) · [02-overall-description.md](../Requirements/02-overall-description.md) |
| **Product** | Value Proposition | Clear value proposition and differentiation from existing alternatives based on an identified need. | [06-Prioritization-and-Evolution.md](../Requirements/06-Prioritization-and-Evolution.md) |
| **Requirements** | Functional Requirements (FR) | Clear, complete, consistent set of 16 Functional Requirements with descriptions and User Stories. | [04-Functional-Requirements.md](../Requirements/04-Functional-Requirements.md) · [Source PDF](../Requirements/Sources/requisitos-finales.pdf) |
| **Requirements** | Non-Functional Requirements (NFR) | Clear, complete, consistent set of 14 Non-Functional Requirements with categories and verification methods. | [05-Non-Functional-Requirements.md](../Requirements/05-Non-Functional-Requirements.md) · [03-Interface.md](../Requirements/03-Interface.md) |
| **Requirements** | Prioritization | Prioritized requirements/user stories backed by an importance and feasibility analysis using a defined method. | [06-Prioritization-and-Evolution.md](../Requirements/06-Prioritization-and-Evolution.md) · [Backlog.md](../Process/Backlog.md) |
| **Requirements** | Artifacts | Use cases including exceptions, user stories with acceptance criteria, and a Use Case Diagram. | [User-Stories.md](../User-Stories/User-Stories.md) · [Use-Case.md](../Use-Case-Specifications/Use-Case.md) · [Use Case Diagram](../Use-Case-Specifications/use-case-diagram.svg) |
| **Design** | Abstraction Process | Initial Class Diagram with relationships and associations, plus traceability between classes and requirements. | [Class-Diagram-v1.md](../Design/Class-Diagram-v1.md) · [Original Diagram (PDF)](../Design/Original-Class-Diagram.pdf) · [Design Overview](../Design/README.md) |
| **Process** | Process Description | Concrete description of the adapted Scrum process, team organization, roles, and responsibilities. | [Process Overview](../Process/README.md) · [Backlog.md](../Process/Backlog.md) |
| **Process** | Process Management | Tracking practices and meeting minutes documenting agreements, tasks, owners, deliverables, and due dates. | [Meeting-Minutes-2026-09-29.md](../Process/Meeting-Minutes-2026-09-29.md) |
| **Process** | Individual Contribution Metric | Objective 100% split per delivery traceable to repository artifacts and tasks. | [Contributions-v1.md](../Process/Contributions-v1.md) |
| **Process** | Repository Organization & Docs | Clean structure, Markdown documentation, initial Java prototype, and GitHub Actions CI. | [src/README.md](../../src/README.md) · [CI Workflow](../../.github/workflows/ci.yml) |
| **Presentation** | Format, Pace & Language | Clear visuals/audio, logical flow, proper Software Engineering terminology, max 5 minutes. | [Delivery 1 Video](https://canva.link/sq8vxoj7gi1wfud) |
| **Competencies** | Generic & Specific Competencies | Arguments explaining how generic and specific competencies are fostered through project activities. | [Process Overview](../Process/README.md) |

---

## Build and Run Initial Prototype (Java 17)

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem src/main/java, src/test/java -Recurse -Filter *.java | ForEach-Object FullName
javac -encoding UTF-8 -d out $files
java -cp out fmatbot.PruebaDominio
```

---

## Repository Structure

```text
.
├── .github/workflows/ci.yml
├── Docs/
│   ├── Deliverables/
│   │   └── Checklist-Delivery-1.xlsx
│   ├── Design/
│   │   ├── Class-Diagram-v1.md
│   │   ├── Original-Class-Diagram.pdf
│   │   └── README.md
│   ├── Process/
│   │   ├── Backlog.md
│   │   ├── Contributions-v1.md
│   │   ├── Meeting-Minutes-2026-09-29.md
│   │   └── README.md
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
│   │   ├── Use-Case.md
│   │   ├── use-case-diagram.dot
│   │   └── use-case-diagram.svg
│   └── User-Stories/
│       └── User-Stories.md
├── src/
│   ├── main/java/fmatbot/
│   ├── test/java/fmatbot/PruebaDominio.java
│   └── README.md
├── .gitignore
├── LICENSE
└── README.md
```
