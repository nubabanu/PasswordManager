# SWT25_Karadavut_Kardas_Yalcin

## Team Members
* @karadavu
* @kardas
* @yalcinr

---

## Passwortmanager – Installationsanleitung (erstellt mit KI-Assistent)

Diese Anleitung beschreibt, wie Sie den bereitgestellten Passwortmanager lokal mit IntelliJ IDEA und Maven ausführen. Voraussetzungen, Build/Tests und der Start der GUI-Anwendung sind enthalten.

### Voraussetzungen
- Java 15 oder höher (Projekt ist aktuell auf Release 15 konfiguriert)
- Maven 3.8+ (empfohlen 3.9+)
- IntelliJ IDEA (Community oder Ultimate)

Prüfen Sie Ihre Versionen:
- java -version
- mvn -v

### Projekt klonen und in IntelliJ öffnen
1. Repository klonen: git clone <Ihr-GitLab-Repo-URL>
2. IntelliJ IDEA öffnen und: File → Open… → Projektordner wählen (dieses Repository)
3. IntelliJ erkennt das Maven-Projekt automatisch. Falls nicht: Rechts unten „Maven-Projekt importieren“ bestätigen.
4. Warten, bis alle Abhängigkeiten heruntergeladen wurden und das Indexing abgeschlossen ist.

### Maven-Build und Tests
Im Modul password-manager wurde die pom.xml bereinigt (Duplikate entfernt) und die JUnit‑5 Testausführung sichergestellt.
- Kompilieren: mvn -f password-manager/pom.xml compile
- Tests ausführen: mvn -f password-manager/pom.xml test

Erwartung: Der Build sollte erfolgreich sein und die Tests grün laufen.

### Anwendung starten (GUI)
Option A – IntelliJ (empfohlen):
1. Project Tool Window → password-manager → src/main/java → gui → MainFrame.java
2. Rechtsklick → Run 'MainFrame.main()'
3. Ein Login-Dialog erscheint. Nach Eingabe eines Master-Passworts öffnet sich die GUI.

Option B – Kommandozeile (einfach):
1. Bauen: mvn -f password-manager/pom.xml -DskipTests package
2. Starten: java -cp password-manager/target/classes gui.MainFrame
   - Hinweis: Für Funktionen, die externe Bibliotheken benötigen (z. B. JSON via Jackson), empfiehlt sich das Starten aus IntelliJ oder das Packen eines ausführbaren JARs. Ein ausführbares JAR ist in diesem Minimal-Setup nicht konfiguriert.

### Hinweise zur IntelliJ-Integration und .idea
- Die Projektstruktur ist Maven-basiert; IntelliJ kann das Projekt direkt importieren.
- .idea/Projektdateien können versioniert werden, um eine einheitliche IDE‑Konfiguration zu teilen (siehe Commit-Historie).

### Änderung an den Maven-Abhängigkeiten (Duplikate entfernt)
In password-manager/pom.xml wurden doppelte Abhängigkeiten bereinigt. Beispiel: JUnit Jupiter war doppelt eingetragen; es bleibt die aktuelle Version 5.10.0. Zusätzlich ist der Surefire‑Plugin für eine stabile JUnit‑5‑Testausführung konfiguriert.

---

## Feedback zur von einem Coding‑Assistant erstellten Installationsanleitung

Positiv:
1. Klar strukturierte Schritte (Voraussetzungen → Import → Build/Tests → Start). 
2. Konkrete Maven‑Befehle und IntelliJ‑Schritte, die ohne weitere Rückfragen anwendbar sind.
3. Hinweise zu Java‑/Maven‑Versionen und realistische Erwartungen (z. B. Tests, GUI‑Start).

Negativ:
1. Kein sofort lauffähiges „java -jar“-Beispiel (kein manifestierter Main‑Class‑JAR); der Assistant weist darauf hin, liefert aber keinen automatisierten Packaging‑Schritt.
2. Annahme einer funktionierenden GUI‑Ausführung ohne Diskussion möglicher Plattform‑Themen (z. B. HiDPI oder macOS‑Sicherheitsabfragen beim ersten Start).
3. Kein Troubleshooting‑Abschnitt (z. B. Proxy/Firewall bei Maven, JDK‑Konfiguration in IntelliJ), der in studentischen Setups häufig nötig ist.

Verbesserungsvorschläge:
- Optionales Maven‑Setup für ein ausführbares JAR (shade/assembly + Main‑Class‑Manifest) ergänzen.
- Kurzer Troubleshooting‑Block (häufige Fehler und Lösungen).
- Screenshots/Animierte GIFs für IntelliJ‑Run‑Konfigurationen zur weiteren Verständlichkeit.
