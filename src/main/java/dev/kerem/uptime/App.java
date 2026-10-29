package dev.kerem.uptime;

import java.time.Duration;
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

    public static void main(String[] args) throws IOException, InterruptedException {
        System.out.println("uptime-monitor başladı");

        List<String> lines = Files.readAllLines(Path.of("urls.txt"));

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5))
                .build();

        while (true) {
            for (String line : lines) {
                try {
                    HttpRequest request = HttpRequest.newBuilder()
                            .uri(URI.create(line))
                            .GET()
                            .timeout(Duration.ofSeconds(10))
                            .build();

                    long start = System.currentTimeMillis();
                    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                    long durationMs = System.currentTimeMillis() - start;
                    System.out.println(line + " -> " + response.statusCode() + " (" + durationMs + " ms.) ");

                } catch (Exception e) {
                    System.out.println(line + " -> DOWN" + " ERRMSG: " + e);
                }
            }
            Thread.sleep(60_000);
        }
    }
}
