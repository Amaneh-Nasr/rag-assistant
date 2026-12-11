# Spring Boot und Spring AI: Notizen

## Spring Boot
- Spring Boot erstellt eine lauffähige Anwendung mit möglichst wenig Konfiguration. Der Tomcat-Server ist bereits eingebaut.
- @SpringBootApplication fasst drei Dinge zusammen: @Configuration, @EnableAutoConfiguration und @ComponentScan.
- Die Auto-Configuration richtet Beans abhängig von den Bibliotheken im Classpath automatisch ein.
- Ein Starter ist eine Sammlung passender Abhängigkeiten. Der Parent in der pom.xml legt die Versionen fest.
- Einstellungen stehen in der Datei application.yaml.
- Mit Dependency Injection übergibt Spring die benötigten Objekte. Die Konstruktor-Injektion ist die empfohlene Variante.
- @RestController markiert eine Klasse, die HTTP-Anfragen beantwortet und die Rückgabe direkt als Antwort sendet.
- DevTools startet die Anwendung bei Änderungen automatisch neu.

## Spring AI
- Spring AI verbindet Spring-Anwendungen mit KI-Modellen, zum Beispiel über Ollama.
- Der ChatClient sendet eine Frage an das Chat-Modell und liefert die Antwort.
- Ein Embedding-Modell wandelt Text in Zahlen (Vektoren) um, damit ähnliche Texte gefunden werden können.
- Ein VectorStore speichert Textstücke zusammen mit ihren Vektoren und sucht die ähnlichsten Treffer.
- Die Spring-AI-BOM hält die Versionen der Spring-AI-Module zueinander passend.