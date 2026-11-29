package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.service.ProductService;

import org.springframework.boot.webmvc.error.ErrorController;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProductController implements  ErrorController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // არსებული პაგინაციის სია
    @GetMapping("/products")
    public String listProducts(@PageableDefault(page = 0, size = 5, sort = "id") Pageable pageable, Model model) {
        Page<Product> productPage = productService.getProducts(pageable);

        model.addAttribute("productPage", productPage);
        model.addAttribute("products", productPage.getContent());
        model.addAttribute("currentPage", productPage.getNumber());
        model.addAttribute("totalPages", productPage.getTotalPages());

        return "products";
    }

    @GetMapping("/test-error")
public String triggerError() {
    throw new RuntimeException("ეს არის ხელოვნური სატესტო შეცდომა!");
}
    // 1. აჩვენებს პროდუქტის დამატების ფორმას
    @GetMapping("/products/new")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        return "product-form"; // აბრუნებს product-form.html ფაილს
    }

    // 2. იღებს ფორმიდან მონაცემებს და ინახავს ბაზაში
    @PostMapping("/products")
    public String saveProduct(@ModelAttribute("product") Product product) {
        productService.saveProduct(product);
        return "redirect:/products"; // შენახვის მერე აბრუნებს სიის გვერდზე
    }
}