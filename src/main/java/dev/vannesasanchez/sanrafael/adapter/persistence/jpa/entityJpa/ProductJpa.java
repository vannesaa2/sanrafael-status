package dev.vannesasanchez.sanrafael.adapter.persistence.jpa.entityJpa;

import dev.vannesasanchez.sanrafael.core.entity.Product;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "product")
public class ProductJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "product_id")
    private String id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(length = 300)
    private String description;

    @Column(name = "health_url", length = 300)
    private String healthUrl;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<ReportJpa> reports = new ArrayList<>();

    public ProductJpa() {
    }

    public Product toDomain() {
        try {
            return new Product(
                    name,
                    description,
                    reports.stream().map(ReportJpa::toDomain).toList(),
                    healthUrl != null ? new java.net.URL(healthUrl) : null
            );
        } catch (Exception e) {
            throw new RuntimeException("URL inválida para producto " + name, e);
        }
    }

    public static ProductJpa fromDomain(Product product) {
        ProductJpa p = new ProductJpa();
        p.name = product.name();
        p.description = product.description();
        p.healthUrl = product.healthURL() != null ? product.healthURL().toString() : null;
        return p;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHealthUrl() {
        return healthUrl;
    }

    public void setHealthUrl(String healthUrl) {
        this.healthUrl = healthUrl;
    }

    public List<ReportJpa> getReports() {
        return reports;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}