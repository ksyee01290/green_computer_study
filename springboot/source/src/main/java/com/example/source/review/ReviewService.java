package com.example.source.review;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.source.DataNotFoundException;
import com.example.source.product.Product;
import com.example.source.user.SiteUser;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;

    public Review create(Product product, String content, SiteUser author){
        Review review = new Review();
        review.setContent(content);
        review.setCreateDate(LocalDateTime.now());
        review.setProduct(product);
        review.setAuthor(author);
        this.reviewRepository.save(review);
        return review;
    }

    public Review getReview(Integer id){
        Optional<Review> review = this.reviewRepository.findById(id);
        if(review.isPresent()){
            return review.get();
        } else {
            throw new DataNotFoundException("review not found");
        }
    }

    public void modify(Review review, String content){
        review.setContent(content);
        review.setModifyDate(LocalDateTime.now());
        this.reviewRepository.save(review);
    }

    public void delete(Review review){
        this.reviewRepository.delete(review);
    }

    public void vote(Review review, SiteUser siteUser){
        review.getVoter().add(siteUser);
        this.reviewRepository.save(review);
    }
}
