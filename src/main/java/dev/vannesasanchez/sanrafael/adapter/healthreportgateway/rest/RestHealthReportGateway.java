package dev.vannesasanchez.sanrafael.adapter.healthreportgateway.rest;

import dev.vannesasanchez.sanrafael.core.dto.ReportDTO;
import dev.vannesasanchez.sanrafael.core.port.HealthReportGateway;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class RestHealthReportGateway implements HealthReportGateway {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public ReportDTO getHealthReport(URL healthUrl) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(healthUrl.toURI())
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                throw new RuntimeException("Respuesta HTTP " + response.statusCode());
            }

            Map<String, Object> body = objectMapper.readValue(
                    response.body(),
                    new TypeReference<Map<String, Object>>() {
                    }
            );
            return ReportDTO.fromMap(body);

        } catch (Exception e) {
            throw new RuntimeException("Error en la consulta de " + healthUrl, e);

        }
    }
}
