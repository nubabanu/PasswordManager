package de.hs.swt25.ueb02;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringSubstitutor;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * Kleines Demo-Programm, das die drei geforderten Dependencies verwendet.
 *
 * - Apache Commons IO: IOUtils.toString(...) um einen InputStream zu lesen
 * - Apache Commons Text: StringSubstitutor für Platzhalterersetzung
 * - Apache Commons Lang: StringUtils für String-Hilfsfunktionen
 */
public class App {

    /**
     * Nutzt Commons IO, um den Inhalt eines InputStreams als String zu lesen.
     */
    public static String readWithCommonsIO(InputStream in) throws Exception {
        return IOUtils.toString(in, StandardCharsets.UTF_8);
    }

    /**
     * Nutzt Commons Text, um Platzhalter wie ${name} in einem Template zu ersetzen.
     */
    public static String substituteWithCommonsText(String template, Map<String, String> values) {
        StringSubstitutor substitutor = new StringSubstitutor(values);
        return substitutor.replace(template);
    }

    /**
     * Nutzt Commons Lang, um einen String umzukehren und zu prüfen, ob er leer/blank ist.
     */
    public static String reverseWithCommonsLang(String input) {
        if (StringUtils.isBlank(input)) {
            return "<blank>";
        }
        return StringUtils.reverse(input);
    }

    public static void main(String[] args) throws Exception {
        // 1) Commons IO Demo
        String text = "Hallo Maven & Commons!";
        try (InputStream in = new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8))) {
            String read = readWithCommonsIO(in);
            System.out.println("[Commons IO] Gelesen: " + read);
        }

        // 2) Commons Text Demo
        String template = "Willkommen ${user}, heute ist ${day}.";
        Map<String, String> ctx = new HashMap<>();
        ctx.put("user", "Alice");
        ctx.put("day", "Dienstag");
        String substituted = substituteWithCommonsText(template, ctx);
        System.out.println("[Commons Text] Ergebnis: " + substituted);

        // 3) Commons Lang Demo
        String reversed = reverseWithCommonsLang("Abc123");
        System.out.println("[Commons Lang] Reverse: " + reversed);
        System.out.println("[Commons Lang] Blank-Check: " + reverseWithCommonsLang("   "));
    }
}
