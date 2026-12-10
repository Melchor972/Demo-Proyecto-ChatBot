# Product Evolution — Delivery 1 to Delivery 2

| Aspect | Delivery 1 | Delivery 2 | Evidence |
| :--- | :--- | :--- | :--- |
| **Product** | Initial definition & domain model | Functional local web prototype | `src/main/java/fmatbot/App.java`, `index.html` |
| **Requirements** | Initial specification (16 FR, 14 NFR) | Refined verifiable criteria & size guards | [06-Prioritization-and-Evolution.md](../Requirements/06-Prioritization-and-Evolution.md) |
| **Class Diagram** | Preliminary domain diagram | Expanded MVC diagram with layer responsibilities | [Class-Diagram-v2.md](../Design/Class-Diagram-v2.md) |
| **Architecture** | Standalone domain classes | Model, View, Controller, Service (MVC) | [Design Overview](../Design/README.md) |
| **Java Implementation** | 5 domain classes + unit tests | MVC packages + embedded JDK 17 HTTP server | `src/main/java/fmatbot/` |
| **Testing** | Domain unit tests (`PruebaDominio`) | Domain tests + 6 HTTP integration checks (`PruebaIntegracion`) | [Test-Results-v2.txt](../Deliverables/Test-Results-v2.txt) |
| **Methodology** | Initial Scrum roles & backlog | Sprint 2 planning, tracking & adjusted metrics | [Sprint-2.md](../Process/Sprint-2.md) |
| **GitHub** | Initial repository (`main` / `primera-entrega`) | Dedicated `segunda-entrega` branch | Branch `segunda-entrega` |

All 16 Functional Requirements and 14 Non-Functional Requirements from Delivery 1 were preserved, keeping anonymous in-memory sessions as the core privacy invariant while building the MVC foundation for Delivery 3.
