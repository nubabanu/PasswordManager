package com.example;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.text.StringEscapeUtils;
import org.apache.commons.text.similarity.LevenshteinDistance;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * Hauptklasse zur Demonstration der Apache Commons Bibliotheken
 *
 * Benötigte Maven-Phasen um Dependencies zu verwenden:
 * 1. validate - Prüft, ob das Projekt korrekt ist
 * 2. compile - Kompiliert den Source Code
 *
 * Zusätzliche wichtige Phasen:
 * - clean - Löscht vorherige Build-Artefakte
 * - test - Führt Unit-Tests aus
 * - package - Erstellt JAR/WAR Datei
 * - install - Installiert Package im lokalen Repository
 * - deploy - Kopiert Package in Remote Repository
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Apache Commons Demonstration ===\n");

        demonstrateCommonsIO();
        System.out.println();

        demonstrateCommonsText();
        System.out.println();

        demonstrateCommonsLang();
    }

    /**
     * Demonstriert die Verwendung von Apache Commons IO
     * Funktionalität: Dateioperationen und I/O Utilities
     */
    private static void demonstrateCommonsIO() {
        System.out.println("--- Apache Commons IO ---");

        try {
            // 1. Temporäre Datei erstellen und schreiben
            File tempFile = File.createTempFile("demo", ".txt");
            String content = "Dies ist ein Beispieltext für Commons IO!";
            FileUtils.writeStringToFile(tempFile, content, StandardCharsets.UTF_8);

            // 2. Datei lesen
            String readContent = FileUtils.readFileToString(tempFile, StandardCharsets.UTF_8);
            System.out.println("Gelesener Inhalt: " + readContent);

            // 3. Dateigröße in lesbarem Format
            long fileSize = FileUtils.sizeOf(tempFile);
            String humanReadableSize = FileUtils.byteCountToDisplaySize(fileSize);
            System.out.println("Dateigröße: " + humanReadableSize);

            // 4. Aufräumen
            FileUtils.delete(tempFile);
            System.out.println("✓ Commons IO erfolgreich demonstriert");

        } catch (IOException e) {
            System.err.println("Fehler bei IO-Operationen: " + e.getMessage());
        }
    }

    /**
     * Demonstriert die Verwendung von Apache Commons Text
     * Funktionalität: String-Manipulationen und Text-Algorithmen
     */
    private static void demonstrateCommonsText() {
        System.out.println("--- Apache Commons Text ---");

        // 1. HTML Escaping
        String htmlText = "<script>alert('XSS')</script>";
        String escapedHtml = StringEscapeUtils.escapeHtml4(htmlText);
        System.out.println("Escaped HTML: " + escapedHtml);

        // 2. Levenshtein-Distanz (Ähnlichkeit zwischen Strings)
        LevenshteinDistance levenshtein = new LevenshteinDistance();
        String word1 = "Katze";
        String word2 = "Tatze";
        Integer distance = levenshtein.apply(word1, word2);
        System.out.println("Levenshtein-Distanz zwischen '" + word1 + "' und '" + word2 + "': " + distance);

        // 3. String-Differenz berechnen
        String similar1 = "Hallo Welt";
        String similar2 = "Hallo Mond";
        int commonPrefixLength = StringUtils.getCommonPrefix(similar1, similar2).length();
        System.out.println("Gemeinsames Präfix von '" + similar1 + "' und '" + similar2 + "': "
                          + similar1.substring(0, commonPrefixLength));

        System.out.println("✓ Commons Text erfolgreich demonstriert");
    }

    /**
     * Demonstriert die Verwendung von Apache Commons Lang
     * Funktionalität: String-Utilities, Random-Generierung, Datum-Formatierung
     */
    private static void demonstrateCommonsLang() {
        System.out.println("--- Apache Commons Lang ---");

        // 1. String-Utilities
        String text = "  Apache Commons  ";
        String capitalized = StringUtils.capitalize(text.trim());
        System.out.println("Kapitalisiert: " + capitalized);

        // 2. String Abbreviation
        String longText = "Dies ist ein sehr langer Text, der abgekürzt werden soll";
        String abbreviated = StringUtils.abbreviate(longText, 30);
        System.out.println("Abgekürzt: " + abbreviated);

        // 3. Random String Generierung
        String randomAlphanumeric = RandomStringUtils.randomAlphanumeric(10);
        System.out.println("Zufälliger String: " + randomAlphanumeric);

        // 4. Datum formatieren
        Date now = new Date();
        String formattedDate = DateFormatUtils.format(now, "dd.MM.yyyy HH:mm:ss");
        System.out.println("Formatiertes Datum: " + formattedDate);

        // 5. String-Vergleich (null-safe)
        String str1 = null;
        String str2 = "Test";
        boolean equals = StringUtils.equals(str1, str2);
        System.out.println("Sind gleich (null-safe): " + equals);

        System.out.println("✓ Commons Lang erfolgreich demonstriert");
    }
}

