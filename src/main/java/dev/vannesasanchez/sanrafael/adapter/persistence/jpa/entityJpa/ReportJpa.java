package dev.vannesasanchez.sanrafael.adapter.persistence.jpa.entityJpa;

import dev.vannesasanchez.sanrafael.core.entity.Report;
import dev.vannesasanchez.sanrafael.core.entity.Event;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "report")
public class ReportJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "report_id")
    private String id;

    @Column(nullable = false)
    private LocalDate date;

    @Column(name = "ram_usage_percentage", nullable = false)
    private int ramUsagePercentage;

    @Column(name = "disk_usage_percentage", nullable = false)
    private int diskUsagePercentage;

    @OneToMany(mappedBy = "report", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<EventJpa> events = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private ProductJpa product;

    public ReportJpa() {
    }

    public Report toDomain() {
        return new Report(
                id,
                date,
                events.stream().map(EventJpa::toDomain).toList(),
                ramUsagePercentage,
                diskUsagePercentage
        );
    }

    public static ReportJpa fromDomain(Report report, ProductJpa product) {
        ReportJpa r = new ReportJpa();
        r.date = report.date();
        r.ramUsagePercentage = report.ramUsagePercentage();
        r.diskUsagePercentage = report.diskUsagePercentage();
        r.product = product;
        List<Event> domainEvents = report.events() == null ? List.of() : report.events();
        domainEvents.forEach(event -> r.events.add(EventJpa.fromDomain(event, r)));
        return r;
    }

    public String getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getRamUsagePercentage() {
        return ramUsagePercentage;
    }

    public int getDiskUsagePercentage() {
        return diskUsagePercentage;
    }

    public List<EventJpa> getEvents() {
        return events;
    }

    public ProductJpa getProduct() {
        return product;
    }
}

