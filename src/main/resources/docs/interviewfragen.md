# Interviewfragen und Antworten

## Was ist RAG?
RAG steht für Retrieval-Augmented Generation. Die Anwendung sucht zuerst passende Textstellen in eigenen Dokumenten und gibt sie zusammen mit der Frage an das Sprachmodell. Die Antwort stützt sich so auf die Dokumente.

## Warum RAG und nicht nur ein Chat mit dem Modell?
Ein Modell kennt meine eigenen Dokumente nicht und kann Dinge erfinden. Mit RAG bekommt es die relevanten Informationen direkt mit der Frage.

## Was ist ein Embedding?
Ein Embedding ist die Darstellung eines Textes als Zahlenfolge. Texte mit ähnlicher Bedeutung haben ähnliche Zahlenfolgen und lassen sich so finden.

## Was ist Chunking?
Lange Dokumente werden in kleinere Textstücke aufgeteilt. So findet die Suche genauere Stellen und das Modell bekommt nicht zu viel Text auf einmal.

## Warum ein lokales Modell mit Ollama?
Die Daten bleiben auf dem eigenen Rechner. Es entstehen keine API-Kosten und ich kann das Verfahren in Ruhe ausprobieren.

## Wofür ist die pom.xml da?
Sie beschreibt das Projekt: Parent, Java-Version und Abhängigkeiten. Die Versionen kommen zentral vom Parent und von der BOM.

## Wie bist du mit einem Problem umgegangen?
Beispiel: Der Maven-Import in IntelliJ schlug fehl. Ich habe den Fehler gelesen, die Maven-Einstellung geprüft und auf das mitgelieferte Maven umgestellt. Danach lief der Import.