package dev.vannesasanchez.sanrafael.config;

import dev.vannesasanchez.sanrafael.adapter.persistence.jpa.JpaProductRepository;
import dev.vannesasanchez.sanrafael.adapter.persistence.jpa.SpringEventRepository;
import dev.vannesasanchez.sanrafael.adapter.persistence.jpa.SpringProductRepository;
import dev.vannesasanchez.sanrafael.adapter.persistence.jpa.SpringReportRepository;
import dev.vannesasanchez.sanrafael.core.port.ProductRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class RepositoryConfig {

    @Bean
    @Primary
    public ProductRepository productRepository(SpringProductRepository productRepo,
                                               SpringReportRepository reportRepo,
                                               SpringEventRepository eventRepo) {
        return new JpaProductRepository(productRepo, reportRepo, eventRepo);
    }
}