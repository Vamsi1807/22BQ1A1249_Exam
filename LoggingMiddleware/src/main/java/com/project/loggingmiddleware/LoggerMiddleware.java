package com.project.loggingmiddleware;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class LoggerMiddleware {

    private static final String LOGGING_ENDPOINT = "http://20.244.56.144/evaluation-service/logs";
    private static final HttpClient httpClient = HttpClient.newHttpClient();

    public static void log(Log logEntry) throws IOException, InterruptedException {
        String jsonBody = buildJson(logEntry);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://20.244.56.144/evaluation-service/logs"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJNYXBDbGFpbXMiOnsiYXVkIjoiaHR0cDovLzIwLjI0NC41Ni4xNDQvZXZhbHVhdGlvbi1zZXJ2aWNlIiwiZW1haWwiOiJ2YW1zaWdvcGF2YXJhcHUwN0BnbWFpbC5jb20iLCJleHAiOjE3NTQwMjU3NTEsImlhdCI6MTc1NDAyNDg1MSwiaXNzIjoiQWZmb3JkIE1lZGljYWwgVGVjaG5vbG9naWVzIFByaXZhdGUgTGltaXRlZCIsImp0aSI6ImZiZTE5NDkyLTI0OGMtNGE4Zi04NWRlLTQ2M2FjNTBkZmQ0YyIsImxvY2FsZSI6ImVuLUlOIiwibmFtZSI6ImdvcGF2YXJhcHUgc3JpIHJhbWEga3Jpc2huYSB2YW1zaSIsInN1YiI6ImQ0OTA0N2QyLTkzOGQtNGE3ZS05ODU5LTJlNjc3MmU1Y2IxOCJ9LCJlbWFpbCI6InZhbXNpZ29wYXZhcmFwdTA3QGdtYWlsLmNvbSIsIm5hbWUiOiJnb3BhdmFyYXB1IHNyaSByYW1hIGtyaXNobmEgdmFtc2kiLCJyb2xsTm8iOiIyMmJxMWExMjQ5IiwiYWNjZXNzQ29kZSI6IlBuVkJGViIsImNsaWVudElEIjoiZDQ5MDQ3ZDItOTM4ZC00YTdlLTk4NTktMmU2NzcyZTVjYjE4IiwiY2xpZW50U2VjcmV0IjoiaENwVkVVWUhIdXlac3NieSJ9.lTLaNv33noGN2GjC_ZFQfrMcsVsjvLt7zayusKOtSt4")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: \n" + response.body());
    }

    private static String buildJson(Log logEntry) {
        return String.format("""
                {
                  "stack": "%s",
                  "level": "%s",
                  "package": "%s",
                  "message": "%s"
                }
                """,
                escape(logEntry.getStack()),
                escape(logEntry.getLevel()),
                escape(logEntry.getPackage1()),
                escape(logEntry.getMessage())
        );
    }

    private static String escape(String value) {
        return value == null ? "" : value.replace("\"", "\\\"");
    }
}
