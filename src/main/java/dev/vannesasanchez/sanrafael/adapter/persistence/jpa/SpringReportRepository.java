package dev.vannesasanchez.sanrafael.adapter.persistence.jpa;

import dev.vannesasanchez.sanrafael.adapter.persistence.jpa.entityJpa.ReportJpa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringReportRepository extends JpaRepository<ReportJpa, String> {
}
