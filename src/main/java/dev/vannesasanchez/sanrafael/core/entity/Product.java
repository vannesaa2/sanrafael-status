package dev.vannesasanchez.sanrafael.core.entity;

import java.net.URL;
import java.util.List;

public record Product(
        String name,
        String description,
        List<Report> reports,
        java.net.URL healthURL
) {
}