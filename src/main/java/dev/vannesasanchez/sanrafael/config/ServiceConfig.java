package dev.vannesasanchez.sanrafael.config;

import dev.vannesasanchez.sanrafael.core.port.HealthReportGateway;
import dev.vannesasanchez.sanrafael.core.port.ProductRepository;
import dev.vannesasanchez.sanrafael.core.service.StatusRequestService;
import dev.vannesasanchez.sanrafael.core.service.StatusService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceConfig {

    @Bean
    public StatusService statusService(ProductRepository productRepository) {
        return new StatusService(productRepository);
    }

    @Bean
    public StatusRequestService statusRequestService(ProductRepository productRepository,
                                                     HealthReportGateway healthReportGateway) {
        return new StatusRequestService(productRepository, healthReportGateway);
    }

    @Bean
    public StatusRequestScheduler statusRequestScheduler(StatusRequestService statusRequestService) {
        return new StatusRequestScheduler(statusRequestService);
    }
}
