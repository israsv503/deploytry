package com.pipeline.deploytry;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class ProductController {

  private final ProductRepository repository;

  public ProductController(ProductRepository repository) {
    this.repository = repository;
  }

  @GetMapping("/")
  public String index(Model model) {
    model.addAttribute("products", repository.findAll());
    model.addAttribute("product", new Product());
    return "index";
  }

  @PostMapping("/add")
  public String addProduct(@ModelAttribute Product product) {
    repository.save(product);
    return "redirect:/";
  }
}
