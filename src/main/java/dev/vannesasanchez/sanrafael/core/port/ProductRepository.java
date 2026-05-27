package dev.vannesasanchez.sanrafael.core.port;

import dev.vannesasanchez.sanrafael.core.entity.Event;
import dev.vannesasanchez.sanrafael.core.entity.Product;
import dev.vannesasanchez.sanrafael.core.entity.Report;

import java.util.List;

public interface ProductRepository {
    Product findProductByName(String name);

    List<Product> findAllProducts();

    void saveProduct(Product product);

    void addReportToProduct(Product product, Report report);

    void saveReportForProduct(Product product, Report report);

    void deleteReport(String reportId);

    void addEventToReport(String reportId, Event event);

    void deleteEvent(String eventId);

    void updateProduct(String name, String newName, String description, String healthUrl);

    void deleteProduct(String name);
}
