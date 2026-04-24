package com.ss15_bai01.controller;

import com.ss15_bai01.reppository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("products", repository.findAll());
        return "search";
    }

    @GetMapping("/search")
    public String search(String category, Double maxPrice, Model model) {
        if (category == null || category.isBlank() || maxPrice == null) {
            model.addAttribute("products", repository.findAll());
        } else {
            model.addAttribute("products",
                    repository.findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
                            category, maxPrice, 0));
        }
        return "search";
    }
}