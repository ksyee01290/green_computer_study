package com.example.source.review;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.source.product.Product;
import com.example.source.product.ProductService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/review")
@RequiredArgsConstructor
@Controller
public class ReviewController {
    private final ProductService productService;
    private final ReviewService reviewService;

    @PostMapping("/create/{id}")
    public String createReview(Model model, @PathVariable("id") Integer id, @Valid ReviewForm reviewForm, BindingResult bindingResult){
        Product product = this.productService.getProduct(id);
        if(bindingResult.hasErrors()){
            model.addAttribute("product", product);
            return "product_detail";
        }
        this.reviewService.create(product, reviewForm.getContent());
        return String.format("redirect:/product/detail/%s", id);
    }

    @GetMapping("/content/{id}")
    public String edit(Model model){
        return "redirect:/product/detail";
    }

    @PostMapping(value = "/delete/{id}")
    public String deletReview(@PathVariable("id") Integer id, @RequestParam("productid") Integer productid){
        this.reviewService.delete(id);
        return  String.format("redirect:/product/detail/%s", productid);
    }
}
