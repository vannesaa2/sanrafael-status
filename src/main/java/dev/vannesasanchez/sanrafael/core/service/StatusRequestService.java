package dev.vannesasanchez.sanrafael.core.service;

import dev.vannesasanchez.sanrafael.core.dto.ReportDTO;
import dev.vannesasanchez.sanrafael.core.entity.Product;
import dev.vannesasanchez.sanrafael.core.entity.Report;
import dev.vannesasanchez.sanrafael.core.port.HealthReportGateway;
import dev.vannesasanchez.sanrafael.core.port.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class StatusRequestService {

    private static final Logger log = LoggerFactory.getLogger(StatusRequestService.class);

    public static final int REQUEST_FREQUENCY = 5;
    public static final TimeUnit REQUEST_FREQUENCY_UNIT = TimeUnit.SECONDS;

    private final ProductRepository repository;
    private final HealthReportGateway healthReportGateway;

    public StatusRequestService(ProductRepository repository, HealthReportGateway healthReportGateway) {
        this.repository = repository;
        this.healthReportGateway = healthReportGateway;
    }

    public void requestStatusOfAllProducts() {
        List<Product> products = repository.findAllProducts();
        products.forEach(this::requestStatusOfProduct);
    }

    private void requestStatusOfProduct(Product product) {
        if (product.healthURL() == null) {
            log.warn("El producto {} no tiene URL de salud configurada", product.name());
            return;
        }

        try {
            ReportDTO reportDTO = healthReportGateway.getHealthReport(product.healthURL());
            Report report = reportDTO.toDomain();
            repository.saveReportForProduct(product, report);
            log.info("Reporte actualizado para {}", product.name());
        } catch (Exception e) {
            log.warn("No se pudo consultar el estado de {} en {}: {}", product.name(), product.healthURL(), e.getMessage());
            log.debug("Detalle del error al consultar {}", product.name(), e);
        }
    }
}