# Java 17 Full MVC Source Code (Delivery 3)

- `src/main/java/fmatbot/App.java`: Server bootstrap wiring routes, per-IP rate limiters, services, repository, and HTML views on `127.0.0.1:8080`.
- `src/main/java/fmatbot/model/`: Domain entities plus immutable `DocumentoOficial` record.
- `src/main/java/fmatbot/controller/`: `ChatController`, `AdminController`, and `RateLimit` (`HttpHandler` implementations).
- `src/main/java/fmatbot/service/`: `ChatService`, `AdminAuth` (HS256 JWT), `MotorRAGService`, `BaseConocimiento`, and optional `OllamaClient`.
- `src/main/java/fmatbot/repository/`: `KnowledgeRepository` encapsulating persistent local storage for official knowledge only.
- `src/main/java/fmatbot/util/`: Lightweight `Json` parser and serializer.
- `src/main/resources/view/`: `index.html` (student chat) and `admin.html` (admin CRUD dashboard).
- `src/test/java/fmatbot/`: `PruebaDominio`, `PruebaIntegracion`, and `PruebaFinal`.
