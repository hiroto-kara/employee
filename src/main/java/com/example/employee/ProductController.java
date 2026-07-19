package com.example.employee;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/products")
    public String products(Model model, @RequestParam(required = false) String keyword) {

        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("products", productRepository.findByNameContaining(keyword));
        }else{
            model.addAttribute("products", productRepository.findAll());
        }
        
        
        return "products";
    }

    @PostMapping("/products/add")
    public String addProduct(@RequestParam String name, @RequestParam int price) {

        Product product = new Product(name, price);
        productRepository.save(product);

        return "redirect:/products";
    }

    @PostMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productRepository.deleteById(id);

        return "redirect:/products";
    }

    @GetMapping("/products/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {

        Product product = productRepository.findById(id).orElseThrow();
    
        model.addAttribute("product" , product);

        return "ProductEdit";
    }

    @PostMapping("/products/update/{id}")
    public String updateProduct(@PathVariable Long id, @RequestParam String name, @RequestParam int price) {

        Product product = productRepository.findById(id).orElseThrow();

        product.setName(name);
        product.setPrice(price);

        productRepository.save(product);

        return "redirect:/products";
    }


    
}
