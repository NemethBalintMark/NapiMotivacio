package org.example.napimotivacio;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class MotivacioService {
    private static final String quoteURL = "https://zenquotes.io/api/random";

    private static Idezet getRandomQuote() {
        try {
            HttpRequest request = HttpRequest.newBuilder().uri(new URI(quoteURL)).GET().build();
            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JSONArray responseArray = new JSONArray(response.body());
            JSONObject responseJSON = responseArray.getJSONObject(0);
            return new Idezet(responseJSON.get("q").toString(), responseJSON.get("a").toString());
        } catch (URISyntaxException use) {
            System.err.println(use.getMessage());
        } catch (IOException ioe) {
            System.err.println(ioe.getMessage());
        } catch (InterruptedException ie) {
            System.err.println(ie.getMessage());
        }

        throw new RuntimeException("Hibás API kérés!");
    }

    private static String getTranslateURL(String text) {
        text = text.replaceAll(" ", "\s");

        return "https://api.mymemory.translated.net/get?q=" + URLEncoder.encode(text, StandardCharsets.UTF_8) + "&langpair=en%7Chu";
    }

    public static Idezet getRandomTranslatedQuote() {
        try {
            Idezet englishQuote = getRandomQuote();
            HttpRequest request = HttpRequest.newBuilder().uri(new URI(getTranslateURL(englishQuote.getQuote()))).GET().build();
            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JSONObject responseJSON = new JSONObject(response.body());
            return new Idezet(responseJSON.getJSONObject("responseData").get("translatedText").toString(), englishQuote.getAuthor());
        } catch (URISyntaxException use) {
            System.err.println(use.getMessage());
        } catch (IOException ioe) {
            System.err.println(ioe.getMessage());
        } catch (InterruptedException ie) {
            System.err.println(ie.getMessage());
        }

        throw new RuntimeException("Hibás API kérés!");
    }
}
