package dev.vannesasanchez.sanrafael.core.entity;

import dev.vannesasanchez.sanrafael.core.constant.Condition;

import java.time.LocalDate;
import java.util.List;

public record Report(
        String id,
        LocalDate date,
        List<Event> events,
        int ramUsagePercentage,
        int diskUsagePercentage
) {
    public Condition calculateCondition() {
        if (isAnyEventWithCondition(Condition.CONDITION_ERROR)) {
            return Condition.CONDITION_ERROR;
        }
        if (isAnyEventWithCondition(Condition.CONDITION_WARNING)) {
            return Condition.CONDITION_WARNING;
        }
        return Condition.CONDITION_ACTIVE;
    }

    private boolean isAnyEventWithCondition(Condition condition) {
        return events.stream().anyMatch(e -> e.condition().equals(condition));
    }
}