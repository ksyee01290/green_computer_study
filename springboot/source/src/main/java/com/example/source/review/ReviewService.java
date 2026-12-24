package com.example.source.review;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.source.product.Product;
import com.example.source.user.SiteUser;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;

    public void create(Product product, String content, SiteUser author){
        Review review = new Review();
        review.setContent(content);
        review.setCreateDate(LocalDateTime.now());
        review.setProduct(product);
        review.setAuthor(author);
        this.reviewRepository.save(review);
    }
    public void delete(Integer id){
        this.reviewRepository.deleteById(id);
    }
}
