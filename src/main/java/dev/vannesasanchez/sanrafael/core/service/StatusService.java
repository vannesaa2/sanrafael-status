package dev.vannesasanchez.sanrafael.core.service;

import dev.vannesasanchez.sanrafael.core.constant.Condition;
import dev.vannesasanchez.sanrafael.core.entity.Event;
import dev.vannesasanchez.sanrafael.core.entity.Product;
import dev.vannesasanchez.sanrafael.core.entity.Report;
import dev.vannesasanchez.sanrafael.core.port.ProductRepository;

import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class StatusService {

    private final ProductRepository productRepository;

    public StatusService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    //Consultas

    public List<Product> findAllProducts() {
        return productRepository.findAllProducts();
    }

    public Product findProductByName(String name) {
        return productRepository.findProductByName(name);
    }

    //Para los productos

    public void saveProduct(String name, String description, URL healthUrl) {
        Product product = new Product(name, description, new ArrayList<>(), healthUrl);
        productRepository.saveProduct(product);
    }

    public void updateProduct(String name, String newName, String description, String healthUrl) {
        productRepository.updateProduct(name, newName, description, healthUrl);
    }

    public void deleteProduct(String name) {
        productRepository.deleteProduct(name);
    }

    //Para los reportes

    public void addReportToProduct(String productName, LocalDate date, int ramUsagePercentage, int diskUsagePercentage) {
        Product product = productRepository.findProductByName(productName);
        Report report = new Report(
                UUID.randomUUID().toString(),
                date,
                new ArrayList<>(),
                ramUsagePercentage,
                diskUsagePercentage
        );
        productRepository.addReportToProduct(product, report);
    }

    public void deleteReport(String reportId) {
        productRepository.deleteReport(reportId);
    }

    //Para los eventos

    public void addEventToReport(String reportId, Condition condition, String description) {
        Event event = new Event(UUID.randomUUID().toString(), condition, description);
        productRepository.addEventToReport(reportId, event);
    }

    public void deleteEvent(String eventId) {
        productRepository.deleteEvent(eventId);
    }
}