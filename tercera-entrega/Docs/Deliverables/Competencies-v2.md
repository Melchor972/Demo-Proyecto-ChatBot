# Generic and Specific Competencies — Delivery 2

## Generic Competencies
- **Technical Communication:** Documenting requirements evolution, MVC diagrams, and traceability matrices clearly in English Markdown for straightforward peer and instructor review.
- **Critical Thinking:** Making explicit engineering trade-offs, such as bounding HTTP payload lengths, keeping visitor sessions strictly in memory, and adopting JDK 17's embedded HTTP server with zero external dependencies.
- **Collaborative Teamwork:** Coordinating Sprint 2 tasks across Scrum Master, UI/UX Designer, and Backend & Frontend Developer roles with measurable story points and acceptance criteria.

## Specific Competencies
- **Object-Oriented Abstraction & Encapsulation:** Protecting session state inside `SesionChatTemporal`, applying composition (`SesionChatTemporal` -> `Mensaje`) and aggregation (`ChatService` -> `Intencion`), and using interface polymorphism (`HttpHandler`).
- **MVC Software Architecture:** Decoupling presentation (`index.html`), HTTP routing (`ChatController`), business orchestration (`ChatService`), and domain entities (`fmatbot.model`).
- **Automated Verification & Version Control:** Writing reproducible domain and HTTP integration tests, running CI via GitHub Actions, and isolating Delivery 2 on the `segunda-entrega` branch.
