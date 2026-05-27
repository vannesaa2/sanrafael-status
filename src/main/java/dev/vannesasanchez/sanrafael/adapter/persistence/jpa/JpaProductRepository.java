package dev.vannesasanchez.sanrafael.adapter.persistence.jpa;

import dev.vannesasanchez.sanrafael.adapter.persistence.jpa.entityJpa.EventJpa;
import dev.vannesasanchez.sanrafael.adapter.persistence.jpa.entityJpa.ProductJpa;
import dev.vannesasanchez.sanrafael.adapter.persistence.jpa.entityJpa.ReportJpa;
import dev.vannesasanchez.sanrafael.core.entity.Event;
import dev.vannesasanchez.sanrafael.core.entity.Product;
import dev.vannesasanchez.sanrafael.core.entity.Report;
import dev.vannesasanchez.sanrafael.core.port.ProductRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class JpaProductRepository implements ProductRepository {

    private final SpringProductRepository productRepo;
    private final SpringReportRepository reportRepo;
    private final SpringEventRepository eventRepo;

    public JpaProductRepository(SpringProductRepository productRepo,
                                SpringReportRepository reportRepo,
                                SpringEventRepository eventRepo) {
        this.productRepo = productRepo;
        this.reportRepo = reportRepo;
        this.eventRepo = eventRepo;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findAllProducts() {
        return productRepo.findAll()
                .stream()
                .map(p -> {
                    // Forzar inicialización de eventos dentro de la sesión
                    p.getReports().forEach(r -> r.getEvents().size());
                    return p.toDomain();
                })
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Product findProductByName(String name) {
        return productRepo.findByName(name)
                .map(p -> {
                    // Forzar inicialización de eventos dentro de la sesión
                    p.getReports().forEach(r -> r.getEvents().size());
                    return p.toDomain();
                })
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + name));
    }

    @Override
    public void saveProduct(Product product) {
        ProductJpa jpa = ProductJpa.fromDomain(product);
        productRepo.save(jpa);
    }

    @Override
    @Transactional
    public void addReportToProduct(Product product, Report report) {
        ProductJpa productJpa = productRepo.findByName(product.name())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + product.name()));

        ReportJpa reportJpa = ReportJpa.fromDomain(report, productJpa);
        productJpa.getReports().add(reportJpa);
        productRepo.save(productJpa);
    }

    @Override
    @Transactional
    public void saveReportForProduct(Product product, Report report) {
        ProductJpa productJpa = productRepo.findByName(product.name())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + product.name()));

        productJpa.getReports().stream()
                .filter(savedReport -> savedReport.getDate().equals(report.date()))
                .toList()
                .forEach(savedReport -> {
                    productJpa.getReports().remove(savedReport);
                    reportRepo.delete(savedReport);
                });

        ReportJpa reportJpa = ReportJpa.fromDomain(report, productJpa);
        productJpa.getReports().add(reportJpa);
        productRepo.save(productJpa);
    }

    @Override
    public void deleteReport(String reportId) {
        reportRepo.deleteById(reportId);
    }

    @Override
    public void addEventToReport(String reportId, Event event) {
        ReportJpa reportJpa = reportRepo.findById(reportId)
                .orElseThrow(() -> new RuntimeException("No se encontró el reporte :" + reportId));

        EventJpa eventJpa = EventJpa.fromDomain(event, reportJpa);
        eventRepo.save(eventJpa);
    }

    @Override
    public void deleteEvent(String eventId) {
        eventRepo.deleteById(eventId);
    }

    @Override
    public void updateProduct(String name, String newName, String description, String healthUrl) {
        ProductJpa p = productRepo.findByName(name)
                .orElseThrow(() -> new RuntimeException("No se encontró el producto : " + name));
        p.setName(newName);
        p.setDescription(description);
        p.setHealthUrl(healthUrl);
        productRepo.save(p);
    }

    @Override
    public void deleteProduct(String name) {
        productRepo.findByName(name).ifPresent(productRepo::delete);
    }
}