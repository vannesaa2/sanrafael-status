package dev.vannesasanchez.sanrafael.config;

import dev.vannesasanchez.sanrafael.core.service.StatusRequestService;
import org.springframework.scheduling.annotation.Scheduled;

public class StatusRequestScheduler {

    private final StatusRequestService statusRequestService;

    public StatusRequestScheduler(StatusRequestService statusRequestService) {
        this.statusRequestService = statusRequestService;
    }

    @Scheduled(
            fixedDelay = StatusRequestService.REQUEST_FREQUENCY * 1000L,
            initialDelay = StatusRequestService.REQUEST_FREQUENCY * 1000L
    )
    public void requestStatusOfAllProducts() {
        statusRequestService.requestStatusOfAllProducts();
    }
}