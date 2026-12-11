# RAG-Assistent

Ein lokaler Assistent, der Fragen anhand eigener Dokumente beantwortet. Alles läuft auf dem eigenen Rechner: Die Sprachmodelle laufen über Ollama, es werden keine Daten an externe Dienste gesendet.

## So funktioniert es

**Beim Start der Anwendung:**
1. Die Markdown-Dateien aus `src/main/resources/docs` werden gelesen.
2. Sie werden in kleine Textstücke (Chunks) von etwa 200 Token geteilt.
3. Für jeden Chunk erzeugt das Embedding-Modell einen Vektor.
4. Chunks und Vektoren werden in einem Vector Store gespeichert.

**Bei einer Frage:**
1. Die Frage wird in einen Vektor umgewandelt.
2. Der Vector Store liefert die ähnlichsten Chunks.
3. Diese Chunks gehen zusammen mit der Frage an das Chat-Modell.
4. Das Modell antwortet nur auf Basis der gefundenen Textstellen. Steht die Antwort nicht in den Dokumenten, sagt es das.

## Technik

- Java 21, Spring Boot 4.2, Spring AI 2.1, Maven
- Ollama mit `qwen3.5:4b` (Chat) und `bge-m3` (Embeddings)
- `SimpleVectorStore` (Vektoren im Arbeitsspeicher)

## Voraussetzungen

- JDK 21
- [Ollama](https://ollama.com) installiert und gestartet
- Etwa 16 GB RAM (so getestet)

## Starten

Modelle laden:

```
ollama pull qwen3.5:4b
ollama pull bge-m3
```

Anwendung starten (Windows):

```
.\mvnw spring-boot:run
```

Auf macOS oder Linux: `./mvnw spring-boot:run`

Beim Start werden die Dokumente eingelesen. Das dauert einen Moment. Danach ist der Assistent erreichbar.

## Benutzung

Frage im Browser stellen:

```
http://localhost:8080/api/chat?question=Was ist Chunking?
```

Die erste Antwort kann länger dauern, weil das Modell erst geladen wird.

Eine Frage, die nicht in den Dokumenten steht, zum Beispiel `Wie wird das Wetter morgen?`, wird mit dem Hinweis beantwortet, dass die Dokumente dazu nichts enthalten.

## Eigene Dokumente verwenden

Lege Markdown-Dateien (`.md`) in `src/main/resources/docs` und starte die Anwendung neu. Die Dateien werden bei jedem Start neu eingelesen.

## Projektstruktur

```
rag-assistant/
├── pom.xml
└── src/main/
    ├── java/de/shiva/rag_assistant/
    │   ├── RagAssistantApplication.java
    │   ├── chat/ChatController.java
    │   ├── config/VectorStoreConfig.java
    │   └── ingestion/DocumentIngestion.java
    └── resources/
        ├── application.yaml
        └── docs/
```

## Einschränkungen

- Der `SimpleVectorStore` liegt im Arbeitsspeicher. Nach einem Neustart werden die Vektoren neu erzeugt.
- Das kleine lokale Modell antwortet auf einem Rechner ohne starke Grafikkarte nur langsam.
- Es werden nur Markdown-Dateien eingelesen.

## Mögliche Erweiterungen

- Vektoren in einer Datei speichern oder PGvector verwenden
- PDF-Dateien einlesen
- Quellenangaben in der Antwort anzeigen
- Einfache Weboberfläche für den Chat