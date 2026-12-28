package com.example.source.product;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.example.source.DataNotFoundException;
import com.example.source.review.Review;
import com.example.source.user.SiteUser;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ProductService {
    private final ProductRepository productRepository;

    private Specification<Product> search(String kw){
        return new Specification<>(){
            private static final long serialVersionUID = 1L;

            @Override
            public Predicate toPredicate(Root<Product> q, CriteriaQuery<?> query, CriteriaBuilder cb){
                query.distinct(true);
                Join<Product, SiteUser> u1 = q.join("author", JoinType.LEFT);
                Join<Product, Review> a = q.join("reviewList", JoinType.LEFT);
                Join<Review, SiteUser> u2 = a.join("author", JoinType.LEFT);
                return cb.or(cb.like(q.get("name"), "%" + kw + "%"), // 제목
                    cb.like(q.get("description"), "%" + kw + "%"), // 내용
                    cb.like(u1.get("username"), "%" + kw + "%"), // 질문 작성자
                    cb.like(a.get("content"), "%" + kw + "%"), // 답변 내용
                    cb.like(u2.get("username"), "%" + kw + "%")); // 답변 작성자
                // return cb.or(cb.like(q.get("name"), "%" + kw + "%")); // 제목만 겸색
            }
        };
    }

    public Page<Product> getList(Integer page, String kw){
        List<Sort.Order> sorts = new ArrayList<>();
        sorts.add(Sort.Order.desc("createDate"));
        Pageable pageable = PageRequest.of(page, 10, Sort.by(sorts));
        Specification<Product> spec = search(kw); //자바로만든 쿼리문 사용할경우
        return this.productRepository.findAll(spec, pageable); // 위와 동일
        // return this.questionRepository.findAllByKeyword(kw, pageable); //그냥 쿼리문으로 사용할경우
    }

    public Product getProduct(Integer id){
        Optional<Product> product = this.productRepository.findById(id);
        if(product.isPresent()){
            return product.get();
        } else {
            throw new DataNotFoundException("question not found");
        }
    }

    public void create(String name, Integer price, String description, SiteUser user){
        Product p = new Product();
        p.setCreateDate(LocalDateTime.now());
        p.setDescription(description);
        p.setName(name);
        p.setPrice(price);
        p.setAuthor(user);
        this.productRepository.save(p);
    }

    public void modify(Product product, String name, Integer price, String description){
        product.setName(name);
        product.setPrice(price);
        product.setDescription(description);
        product.setModifyDate(LocalDateTime.now());
        this.productRepository.save(product);
    }

    public void delete(Product product){
        this.productRepository.delete(product);
    }

    public void vote(Product product, SiteUser siteUser){
        product.getVoter().add(siteUser);
        this.productRepository.save(product);
    }


}
