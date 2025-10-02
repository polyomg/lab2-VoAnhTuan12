package com.example.lab2;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class ProductController {
    private List<Product> items = new ArrayList<>();
    public ProductController() {
        items.add(new Product("Product A", 10));
        items.add(new Product("Product B", 20));
    }
    // Mở form nhập sản phẩm
    @GetMapping("/product/form")
    public String form(Model model) {
        model.addAttribute("p", new Product("IPhone 30", 5000.0));
        return "product/form";
    }

    // Lưu sản phẩm từ form và chuyển sang list
    @PostMapping("/product/save")
    public String save(@ModelAttribute("p") Product p) {
        items.add(p);
        return "redirect:/product/list";
    }

    // Hiển thị danh sách sản phẩm
    @GetMapping("/product/list")
    public String list(Model model) {
        model.addAttribute("items", items);
        return "product/list";
    }
}
