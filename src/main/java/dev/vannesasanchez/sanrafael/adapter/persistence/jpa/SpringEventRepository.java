package dev.vannesasanchez.sanrafael.adapter.persistence.jpa;

import dev.vannesasanchez.sanrafael.adapter.persistence.jpa.entityJpa.EventJpa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringEventRepository extends JpaRepository<EventJpa, String> {
}
