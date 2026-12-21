package com.example.source.review;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.source.product.Product;
import com.example.source.product.ProductService;

import ch.qos.logback.core.model.Model;
import lombok.RequiredArgsConstructor;

@RequestMapping("/review")
@RequiredArgsConstructor
@Controller
public class ReviewController {
    private final ProductService productService;
    private final ReviewService reviewService;

    @PostMapping("/create/{id}")
    public String createReview(Model model, @PathVariable("id") Integer id, @RequestParam(value="content") String content){
        Product product = this.productService.getProduct(id);
        this.reviewService.create(product, content);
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
