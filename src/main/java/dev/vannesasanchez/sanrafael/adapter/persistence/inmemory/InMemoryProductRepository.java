package dev.vannesasanchez.sanrafael.adapter.persistence.inmemory;

import dev.vannesasanchez.sanrafael.core.entity.Event;
import dev.vannesasanchez.sanrafael.core.entity.Product;
import dev.vannesasanchez.sanrafael.core.entity.Report;
import dev.vannesasanchez.sanrafael.core.port.ProductRepository;

import java.util.ArrayList;
import java.util.List;

public class InMemoryProductRepository implements ProductRepository {
    private final List<Product> products = new ArrayList<>();

    @Override
    public List<Product> findAllProducts() {
        return products;
    }

    @Override
    public void saveProduct(Product product) {
        products.add(product);
    }

    @Override
    public void addReportToProduct(Product product, Report report) {
        for (Product p : products) {
            if (p.equals(product)) {
                p.reports().add(report);
                break;
            }
        }
    }

    @Override
    public void saveReportForProduct(Product product, Report report) {
        for (Product p : products) {
            if (p.equals(product)) {
                p.reports().removeIf(savedReport -> savedReport.date().equals(report.date()));
                p.reports().add(report);
                break;
            }
        }
    }

    @Override
    public void deleteReport(String reportId) {
        for (Product p : products) {
            p.reports().removeIf(report -> report.id().equals(reportId));
        }
    }

    @Override
    public void addEventToReport(String reportId, Event event) {
        for (Product p : products) {
            for (Report r : p.reports()) {
                if (r.id().equals(reportId)) {
                    r.events().add(event);
                    return;
                }
            }
        }
    }

    @Override
    public void deleteEvent(String eventId) {
        for (Product p : products) {
            for (Report r : p.reports()) {
                r.events().removeIf(event -> event.id().equals(eventId));
            }
        }
    }

    @Override
    public Product findProductByName(String name) {
        return products.stream()
                .filter(p -> p.name().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No se encontro el producto : " + name));
    }

    @Override
    public void updateProduct(String name, String newName, String description, String healthUrl) {
        //Por ahor ano lo metemos memoria
    }

    @Override
    public void deleteProduct(String name) {
        products.removeIf(p -> p.name().equalsIgnoreCase(name));
    }
}
