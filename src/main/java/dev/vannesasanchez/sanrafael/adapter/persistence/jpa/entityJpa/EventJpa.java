package dev.vannesasanchez.sanrafael.adapter.persistence.jpa.entityJpa;

import dev.vannesasanchez.sanrafael.core.constant.Condition;
import dev.vannesasanchez.sanrafael.core.entity.Event;
import jakarta.persistence.*;

@Entity
@Table(name = "event")
public class EventJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "event_id")
    private String id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Condition condition;

    @Column(nullable = false, length = 300)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "report_id", nullable = false)
    private ReportJpa report;

    public EventJpa() {
    }

    public Event toDomain() {
        return new Event(id, condition, description);
    }

    public static EventJpa fromDomain(Event event, ReportJpa report) {
        EventJpa e = new EventJpa();
        e.condition = event.condition();
        e.description = event.description();
        e.report = report;
        return e;
    }

    public String getId() {
        return id;
    }

    public Condition getCondition() {
        return condition;
    }

    public String getDescription() {
        return description;
    }

    public ReportJpa getReport() {
        return report;
    }
}
