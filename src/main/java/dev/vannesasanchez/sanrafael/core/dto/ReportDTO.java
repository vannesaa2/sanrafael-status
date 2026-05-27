package dev.vannesasanchez.sanrafael.core.dto;

import dev.vannesasanchez.sanrafael.core.constant.Condition;
import dev.vannesasanchez.sanrafael.core.entity.Event;
import dev.vannesasanchez.sanrafael.core.entity.Report;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

public record ReportDTO(
        LocalDate date,
        List<EventDTO> events,
        int ramUsagePercentage,
        int diskUsagePercentage
) {

    public static ReportDTO fromMap(Map<String, Object> source) {
        return new ReportDTO(
                parseDate(source.get("date")),
                parseEvents(source.get("events")),
                readInt(source, "ramUsagePercentage", "ramPercentage", "ram"),
                readInt(source, "diskUsagePercentage", "diskPercentage", "disk")
        );
    }

    public Report toDomain() {
        List<Event> domainEvents = events == null
                ? List.of()
                : events.stream().map(EventDTO::toDomain).toList();

        return new Report(
                UUID.randomUUID().toString(),
                date != null ? date : LocalDate.now(),
                domainEvents,
                ramUsagePercentage,
                diskUsagePercentage
        );
    }

    private static LocalDate parseDate(Object value) {
        if (value == null) {
            return LocalDate.now();
        }

        String text = value.toString().trim();
        if (text.isEmpty()) {
            return LocalDate.now();
        }

        try {
            return LocalDate.parse(text);
        } catch (DateTimeParseException ignored) {
            if (text.length() >= 10) {
                return LocalDate.parse(text.substring(0, 10));
            }
            throw ignored;
        }
    }

    @SuppressWarnings("unchecked")
    private static List<EventDTO> parseEvents(Object value) {
        if (!(value instanceof List<?> rawEvents)) {
            return List.of();
        }

        List<EventDTO> parsedEvents = new ArrayList<>();
        for (Object rawEvent : rawEvents) {
            if (rawEvent instanceof Map<?, ?> eventMap) {
                parsedEvents.add(new EventDTO(
                        readString((Map<String, Object>) eventMap, "id"),
                        parseCondition(eventMap.get("condition")),
                        readString((Map<String, Object>) eventMap, "description")
                ));
            }
        }
        return parsedEvents;
    }

    private static int readInt(Map<String, Object> source, String... keys) {
        for (String key : keys) {
            Object value = source.get(key);
            if (value instanceof Number number) {
                return number.intValue();
            }
            if (value != null && !value.toString().isBlank()) {
                return Integer.parseInt(value.toString());
            }
        }
        return 0;
    }

    private static String readString(Map<String, Object> source, String key) {
        Object value = source.get(key);
        return value == null ? null : value.toString();
    }

    private static Condition parseCondition(Object value) {
        if (value == null || value.toString().isBlank()) {
            return Condition.CONDITION_ACTIVE;
        }

        String normalized = value.toString().trim().toUpperCase(Locale.ROOT);
        if (!normalized.startsWith("CONDITION_")) {
            normalized = "CONDITION_" + normalized;
        }
        return Condition.valueOf(normalized);
    }

    public record EventDTO(String id, Condition condition, String description) {
        public Event toDomain() {
            return new Event(
                    id != null && !id.isBlank() ? id : UUID.randomUUID().toString(),
                    condition != null ? condition : Condition.CONDITION_ACTIVE,
                    description != null ? description : "Sin descripcion"
            );
        }
    }
}
