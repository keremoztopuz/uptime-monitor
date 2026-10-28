package dev.kerem.uptime;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class App {

    public static void main(String[] args) throws IOException {
        System.out.println("uptime-monitor başladı");

        List<String> lines = Files.readAllLines(Path.of("urls.txt"));

        HttpClient client = HttpClient.newHttpClient();

        for (String line : lines) {
            try {
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(line))
                        .GET()
                        .build();

                long start = System.currentTimeMillis();
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                long durationMs = System.currentTimeMillis() - start;
                System.out.println(line + " -> " + response.statusCode() + " (" + durationMs + " ms.) ");

            } catch (Exception e) {
                e.getClass().getSimpleName();
                System.out.println(line + " -> DOWN");
                System.out.println(e);
            }
        }
    }
}
