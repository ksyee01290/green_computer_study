package com.example.source.product;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.source.review.ReviewForm;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/product")
@RequiredArgsConstructor
@Controller
public class ProductController {
    private final ProductService productService;

    @GetMapping("/list")
    public String list(Model model, @RequestParam(value = "page", defaultValue = "0") int page){
        Page<Product> paging = this.productService.getList(page);
        model.addAttribute("paging", paging);
        return "product_list";
    }

    @GetMapping(value = "/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id, ReviewForm reviewForm){
        Product product = this.productService.getProduct(id);
        model.addAttribute("product", product);
        return "product_detail";
    }
    
    @GetMapping("/create")
    public String create(ProductForm productForm){
        return "product_form";
    }

    @PostMapping(value = "/create")
    public String createProduct(@Valid ProductForm productForm, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "product_form";
        }
        this.productService.create(productForm.getName(), productForm.getPrice(), productForm.getDescription());
        return "redirect:/product/list";
    }

    @PostMapping(value = "/delete/{id}")
    public String deletProduct(@PathVariable("id") Integer id){
        this.productService.delete(id);
        return "redirect:/product/list";
    }

    @GetMapping("/update/{id}")
    public String update(Model model, @PathVariable("id") Integer id, ProductForm productForm){
        Product product = this.productService.getProduct(id);
        model.addAttribute("product", product);
        return "product_update";
    }

    @PostMapping(value = "/update/{id}")
    public String updateProduct(@Valid ProductForm productForm, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "product_update";
        }
        this.productService.update(productForm.getName(), productForm.getPrice(), productForm.getDescription());
        return "redirect:/product/list";
    }



}
