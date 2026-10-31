package dev.kerem.uptime;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

@Service
public class UptimeChecker {

    // Metodun dışında: her turda yeni client açılmasın, bağlantılar tekrar kullanılsın
    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    @Scheduled(fixedRate = 60_000)
    public void checkAll() throws IOException {
        List<String> lines = Files.readAllLines(Path.of("urls.txt"));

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
    }
}
