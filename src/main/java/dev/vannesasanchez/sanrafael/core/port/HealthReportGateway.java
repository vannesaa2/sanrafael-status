package dev.vannesasanchez.sanrafael.core.port;

import dev.vannesasanchez.sanrafael.core.dto.ReportDTO;

import java.net.URL;

public interface HealthReportGateway {
    ReportDTO getHealthReport(URL healthUrl);
}
