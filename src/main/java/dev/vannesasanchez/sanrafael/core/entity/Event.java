package dev.vannesasanchez.sanrafael.core.entity;

import dev.vannesasanchez.sanrafael.core.constant.Condition;

public record Event(
        String id,
        Condition condition,
        String description
) {
}