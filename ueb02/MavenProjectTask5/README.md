# UEB02 – First Maven Project

Dieses kleine Maven‑Projekt demonstriert die Integration von drei Bibliotheken aus dem Maven Central Repository und deren Verwendung in einer Main‑Methode.

Pfad: DevTasks/ueb02/first-maven-project

## Eingebundene Abhängigkeiten (aus Maven Central)
1. Apache Commons IO – `commons-io:commons-io`
2. Apache Commons Text – `org.apache.commons:commons-text`
3. Apache Commons Lang – `org.apache.commons:commons-lang3`

Die Versionen sind in der pom.xml als Properties definiert.

## Verwendete Methoden (Beispiele in main)
Siehe Klasse `src/main/java/de/hs/swt25/ueb02/App.java`:
- Commons IO: `IOUtils.toString(InputStream, Charset)` – liest einen InputStream als String
- Commons Text: `StringSubstitutor.replace(...)` – ersetzt Platzhalter im Template
- Commons Lang: `StringUtils.reverse(String)` und `StringUtils.isBlank(String)` – String‑Hilfsmethoden

## Maven‑Phasen, damit Dependencies verwendet werden können
Um die Dependencies herunterzuladen und kompilieren zu können, reicht es, die Phase `compile` auszuführen. Maven führt dabei implizit alle vorhergehenden Phasen bis einschließlich `compile` aus:

1. validate – Projektstruktur validieren
2. initialize – Projekt initialisieren
3. generate-sources – optionale Quellcode‑Generierung
4. process-sources – Quellen vorverarbeiten
5. generate-resources – optionale Ressourcenerzeugung
6. process-resources – Ressourcen in target/classes kopieren
7. compile – Quellcode kompilieren und dabei Compile‑Dependencies auflösen

Empfohlene Kommandos:
- Nur prüfen/validieren: `mvn -f DevTasks/ueb02/first-maven-project/pom.xml validate`
- Kompilieren (lädt dabei Dependencies): `mvn -f DevTasks/ueb02/first-maven-project/pom.xml compile`
- Optional: Clean vorab: `mvn -f DevTasks/ueb02/first-maven-project/pom.xml clean compile`
- Optional: Abhängigkeitsbaum anzeigen: `mvn -f DevTasks/ueb02/first-maven-project/pom.xml dependency:tree`

## Starten des Demo‑Programms
- Aus IntelliJ: Rechtsklick auf `App.main()` → Run
- Oder via CLI (Klassenpfad aus target/classes):
  1. `mvn -f DevTasks/ueb02/first-maven-project/pom.xml -DskipTests package`
  2. `java -cp DevTasks/ueb02/first-maven-project/target/classes:$(mvn -q -f DevTasks/ueb02/first-maven-project/pom.xml -DincludeScope=compile -DskipTests dependency:build-classpath -Dmdep.outputFile=/dev/stdout | tail -n1) de.hs.swt25.ueb02.App`

Hinweis: Der zweite Schritt baut den Klassenpfad aus den Compile‑Dependencies. Unter Windows ersetzen Sie den Klassenpfad‑Separator `:` durch `;`.

## Dependency‑Diagramm (IntelliJ IDEA Ultimate)
So erzeugen Sie das Abhängigkeits‑Diagramm:
1. Öffnen Sie `pom.xml` in IntelliJ Ultimate.
2. Rechtsklick in die pom.xml → Diagrams → Show Dependencies.
   - Alternativ: View → Tool Windows → Maven → klicken Sie auf das Diagramm‑Symbol.
3. IntelliJ zeigt ein Graph‑Diagramm mit dem Modul und seinen abhängigen Artefakten (inkl. Transitive Dependencies).
4. Optional können Sie das Diagramm als Bild exportieren (Toolbar im Diagrammfenster: Export).

## Branch/Release‑Hinweis
Die Aufgabe verlangt, dass dieses Projekt nur im Branch `ueb02` und dem zugehörigen Release existiert. Bitte stellen Sie daher in Ihrem Repository sicher, dass die Änderungen in den entsprechenden Branch gemerged und ein Release erstellt wird.
