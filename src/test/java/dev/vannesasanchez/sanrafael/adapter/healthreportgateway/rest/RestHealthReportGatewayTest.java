package dev.vannesasanchez.sanrafael.adapter.healthreportgateway.rest;

import com.sun.net.httpserver.HttpServer;
import dev.vannesasanchez.sanrafael.core.constant.Condition;
import org.junit.jupiter.api.Test;

import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class RestHealthReportGatewayTest {

    @Test
    void convertsJsonHealthResponseIntoReportDto() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(0), 0);
        server.createContext("/api/health", exchange -> {
            byte[] response = """
                    {
                      "date": "2026-05-22",
                      "ramPercentage": 55,
                      "diskPercentage": 66,
                      "events": [
                        {
                          "condition": "warning",
                          "description": "Uso de RAM elevado"
                        }
                      ]
                    }
                    """.getBytes(StandardCharsets.UTF_8);

            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.length);
            try (OutputStream outputStream = exchange.getResponseBody()) {
                outputStream.write(response);
            }
        });

        server.start();
        try {
            var gateway = new RestHealthReportGateway();
            var dto = gateway.getHealthReport(
                    URI.create("http://localhost:" + server.getAddress().getPort() + "/api/health").toURL()
            );
            var report = dto.toDomain();

            assertThat(report.date()).isEqualTo(LocalDate.of(2026, 5, 22));
            assertThat(report.ramUsagePercentage()).isEqualTo(55);
            assertThat(report.diskUsagePercentage()).isEqualTo(66);
            assertThat(report.events()).hasSize(1);
            assertThat(report.events().getFirst().condition()).isEqualTo(Condition.CONDITION_WARNING);
            assertThat(report.events().getFirst().description()).isEqualTo("Uso de RAM elevado");
        } finally {
            server.stop(0);
        }
    }
}
