package dev.vannesasanchez.sanrafael.adapter.ui.controller;

import dev.vannesasanchez.sanrafael.core.service.StatusService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.net.URL;

@Controller
@RequestMapping("/admin/products")
public class AdminProductController {

    private static final Logger log = LoggerFactory.getLogger(AdminProductController.class);

    private final StatusService statusService;

    public AdminProductController(StatusService statusService) {
        this.statusService = statusService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("products", statusService.findAllProducts());
        return "admin/products/list";
    }

    @GetMapping("/new")
    public String newForm() {
        return "admin/products/form";
    }

    @PostMapping
    public String create(@RequestParam String name,
                         @RequestParam String description,
                         @RequestParam String healthUrl) {
        try {
            statusService.saveProduct(name, description, new URL(healthUrl));
        } catch (Exception e) {
            log.error("Error al crear el producto '{}': {}", name, e.getMessage(), e);
            return "redirect:/admin/products?error";
        }
        return "redirect:/admin/products";
    }

    @GetMapping("/{name}/edit")
    public String editForm(@PathVariable String name, Model model) {
        model.addAttribute("product", statusService.findProductByName(name));
        return "admin/products/edit";
    }

    @PostMapping("/{name}/edit")
    public String update(@PathVariable String name,
                         @RequestParam String newName,
                         @RequestParam String description,
                         @RequestParam String healthUrl) {
        statusService.updateProduct(name, newName, description, healthUrl);
        return "redirect:/admin/products";
    }

    @PostMapping("/{name}/delete")
    public String delete(@PathVariable String name) {
        statusService.deleteProduct(name);
        return "redirect:/admin/products";
    }
}