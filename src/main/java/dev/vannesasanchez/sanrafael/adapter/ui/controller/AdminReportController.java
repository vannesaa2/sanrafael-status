package dev.vannesasanchez.sanrafael.adapter.ui.controller;

import dev.vannesasanchez.sanrafael.core.constant.Condition;
import dev.vannesasanchez.sanrafael.core.service.StatusService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/admin/products/{productName}/reports")
public class AdminReportController {

    private final StatusService statusService;

    public AdminReportController(StatusService statusService) {
        this.statusService = statusService;
    }

    @GetMapping
    public String list(@PathVariable String productName,
                       @RequestParam(required = false) String date,
                       Model model) {
        var product = statusService.findProductByName(productName);
        var reports = product.reports();

        if (date != null && !date.isEmpty()) {
            LocalDate filterDate = LocalDate.parse(date);
            reports = reports.stream()
                    .filter(r -> r.date().equals(filterDate))
                    .toList();
        }

        model.addAttribute("product", product);
        model.addAttribute("reports", reports);
        model.addAttribute("conditions", Condition.values());
        return "admin/reports/list";
    }

    @PostMapping
    public String create(@PathVariable String productName,
                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                         @RequestParam int ramPercentage,
                         @RequestParam int diskPercentage) {
        statusService.addReportToProduct(productName, date, ramPercentage, diskPercentage);
        return "redirect:/admin/products/" + productName + "/reports";
    }

    @PostMapping("/{reportId}/delete")
    public String deleteReport(@PathVariable String productName,
                               @PathVariable String reportId) {
        statusService.deleteReport(reportId);
        return "redirect:/admin/products/" + productName + "/reports";
    }

    @PostMapping("/{reportId}/events")
    public String addEvent(@PathVariable String productName,
                           @PathVariable String reportId,
                           @RequestParam Condition condition,
                           @RequestParam String description) {
        statusService.addEventToReport(reportId, condition, description);
        return "redirect:/admin/products/" + productName + "/reports";
    }

    @PostMapping("/{reportId}/events/{eventId}/delete")
    public String deleteEvent(@PathVariable String productName,
                              @PathVariable String reportId,
                              @PathVariable String eventId) {
        statusService.deleteEvent(eventId);
        return "redirect:/admin/products/" + productName + "/reports";
    }
}