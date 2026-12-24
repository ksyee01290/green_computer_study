package com.example.source.product;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lombok.RequiredArgsConstructor;

@RequestMapping("/product")
@RequiredArgsConstructor
@Controller
public class ProductController {
    private final ProductService productService;

    @GetMapping("/list")
    public String list(Model model){
        List<Product> productList = this.productService.getList();
        model.addAttribute("productList", productList);
        return "product_list";
    }

    @GetMapping(value = "/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id){
        Product product = this.productService.getProduct(id);
        model.addAttribute("product", product);
        return "product_detail";
    }
    
    @GetMapping("/create")
    public String create(){
        return "product_form";
    }

    @PostMapping(value = "/create")
    public String createProduct(@RequestParam(value="name") String name, @RequestParam(value="price") Integer price, @RequestParam(value="description") String description){
        this.productService.create(name,price,description);
        return "redirect:/product/list";
    }

    @PostMapping(value = "/delete/{id}")
    public String deletProduct(@PathVariable("id") Integer id){
        this.productService.delete(id);
        return "redirect:/product/list";
    }

    @GetMapping("/update/{id}")
    public String update(@PathVariable("id") Integer id, Model model){
        Product product = this.productService.getProduct(id);
        model.addAttribute("product", product);
        return "product_update";
    }

    @PostMapping(value = "/update")
    public String updateProduct(@RequestParam(value="name") String name, @RequestParam(value="price") Integer price, @RequestParam(value="description") String description){
        this.productService.update(name, price, description);
        return "redirect:/product/list";
    }



}
