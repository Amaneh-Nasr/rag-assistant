# Projekt: RAG-Assistent

## Ziel
Ein lokaler Assistent, der Fragen zu eigenen Dokumenten beantwortet.

## Technik
- Java 21, Spring Boot 4.2.0, Spring AI 2.1.0, Maven
- Ollama für lokale Modelle
- Chat-Modell: qwen3.5:4b
- Embedding-Modell: bge-m3 (mehrsprachig)
- Vector Store: SimpleVectorStore aus der Bibliothek spring-ai-vector-store
- Konfiguration in application.yaml

## Entscheidungen
- Maven: weit verbreitet und mir bereits bekannt.
- Jar: Der Server ist eingebaut, die Anwendung startet mit java -jar.
- YAML: Verschachtelte Einstellungen sind gut lesbar.
- Java 21: Version mit langfristigem Support (LTS).
- Temperatur 0.3: sachlichere Antworten, passend für RAG.
- think: false und num-predict: 300: schnellere, begrenzte Antworten.
- SimpleVectorStore: Es ist keine separate Datenbank nötig, das ist gut zum Lernen. Später kann zum Beispiel PGvector verwendet werden.
- Chunking (200 Token): Kleine Textstücke liefern genauere Treffer als ganze Dateien.
- Systemanweisung (defaultSystem): Das Modell soll nur anhand der Dokumente antworten, damit es nichts erfindet.

## Aktueller Stand
Der Assistent beantwortet Fragen anhand der eigenen Dokumente. Beim Start liest die Klasse DocumentIngestion alle Markdown-Dateien aus dem Ordner docs, teilt sie in Chunks und speichert sie als Vektoren im SimpleVectorStore. Der Endpunkt /api/chat nutzt den QuestionAnswerAdvisor: Er sucht zur Frage die ähnlichsten Chunks und gibt sie zusammen mit der Frage an das Modell. Fragen, die nicht in den Dokumenten stehen, beantwortet das Modell ehrlich mit "nicht enthalten". Die Vektoren liegen im Arbeitsspeicher und werden bei jedem Start neu erzeugt.

## Aufgetretene Probleme
- Maven-Import in IntelliJ schlug fehl. Lösung: das mitgelieferte Maven (Bundled) verwenden.
- Die Anwendung lief mit Java 24 statt 21. Lösung: das JDK in der Run Configuration ändern.
- Der Browser lud endlos. Lösung: num-predict setzen und die Anwendung neu starten.
- Die Abhängigkeit spring-ai-vector-store wurde ohne Version nicht gefunden. Lösung: Die Version ${spring-ai.version} ausdrücklich angeben.
- IntelliJ meldete einen falschen Paketnamen. Ursache: Der Projektname rag-assistant wird im Paket zu rag_assistant. Lösung: die package-Zeile an den Ordnerpfad anpassen.