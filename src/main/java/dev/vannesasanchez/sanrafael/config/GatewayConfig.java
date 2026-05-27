package dev.vannesasanchez.sanrafael.config;

import dev.vannesasanchez.sanrafael.adapter.healthreportgateway.rest.RestHealthReportGateway;
import dev.vannesasanchez.sanrafael.core.port.HealthReportGateway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public HealthReportGateway healthReportGateway() {
        return new RestHealthReportGateway();
    }
}
