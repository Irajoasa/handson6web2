package com._6.handson6;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/products")
public class ProductController {

    @GetMapping
    public String showListProduct() {
        return "products/list";
    }

    @GetMapping("/add")
    public String showAddFormProduct(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", Category.values());
        return "products/form";
    }

    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product, RedirectAttributes redirectAttributes) {


        System.out.println("Saved product data: ");
        System.out.println("+ id: " + product.getId());
        System.out.println("+ name: " + product.getName());
        System.out.println("+ price: " + product.getPrice());
        System.out.println("+ stock: " + product.getStock());
        System.out.println("+ description: " + product.getDescription());
        System.out.println("+ active: " + product.getActive());
        System.out.println("+ category: " + product.getCategory());

        redirectAttributes.addFlashAttribute("message", "Product saved successfully!");
        return "redirect:/products";
    }
}