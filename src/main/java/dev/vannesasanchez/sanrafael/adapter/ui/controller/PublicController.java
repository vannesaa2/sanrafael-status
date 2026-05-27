package dev.vannesasanchez.sanrafael.adapter.ui.controller;

import dev.vannesasanchez.sanrafael.core.constant.Condition;
import dev.vannesasanchez.sanrafael.core.entity.Product;
import dev.vannesasanchez.sanrafael.core.entity.Report;
import dev.vannesasanchez.sanrafael.core.service.StatusService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class PublicController {

    private final StatusService statusService;

    public PublicController(StatusService statusService) {
        this.statusService = statusService;
    }

    @GetMapping("/")
    public String home(Model model) {
        List<Product> products = statusService.findAllProducts();

        String globalStatus = "ACTIVE";
        for (Product p : products) {
            for (Report report : p.reports()) {
                String condition = report.calculateCondition().name();
                if (condition.equals("CONDITION_ERROR")) {
                    globalStatus = "ERROR";
                    break;
                } else if (condition.equals("CONDITION_WARNING")) {
                    globalStatus = "WARNING";
                }
            }
        }

        // Calcular uptime por producto: porcentaje de reportes CONDITION_ACTIVE
        Map<String, String> uptimeMap = new LinkedHashMap<>();
        for (Product p : products) {
            List<Report> reports = p.reports();
            if (reports.isEmpty()) {
                uptimeMap.put(p.name(), "100.00");
            } else {
                long ok = reports.stream()
                        .filter(r -> r.calculateCondition() == Condition.CONDITION_ACTIVE)
                        .count();
                double pct = ok * 100.0 / reports.size();
                uptimeMap.put(p.name(), String.format("%.2f", pct));
            }
        }

        model.addAttribute("products", products);
        model.addAttribute("globalStatus", globalStatus);
        model.addAttribute("uptimeMap", uptimeMap);
        return "public/index";
    }

    @GetMapping("/status/{productName}")
    public String productDetail(@PathVariable String productName, Model model) {
        Product product = statusService.findProductByName(productName);

        // Uptime del producto
        List<Report> reports = product.reports();
        String uptime;
        if (reports.isEmpty()) {
            uptime = "100.00";
        } else {
            long ok = reports.stream()
                    .filter(r -> r.calculateCondition() == Condition.CONDITION_ACTIVE)
                    .count();
            uptime = String.format("%.2f", ok * 100.0 / reports.size());
        }

        model.addAttribute("product", product);
        model.addAttribute("uptime", uptime);
        return "public/detail";
    }
}