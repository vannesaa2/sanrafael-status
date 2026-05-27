package dev.vannesasanchez.sanrafael.adapter.persistence.jpa;

import dev.vannesasanchez.sanrafael.adapter.persistence.jpa.entityJpa.ProductJpa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringProductRepository extends JpaRepository<ProductJpa, String> {

    Optional<ProductJpa> findByName(String name);
}
