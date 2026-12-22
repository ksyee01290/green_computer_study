package com.example.source.product;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
// import org.springframework.data.domain.Sort;
// import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.example.source.DataNotFoundException;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ProductService {
    private final ProductRepository productRepository;

    public Page<Product> getList(Integer page){
        List<Sort.Order> sorts = new ArrayList<>();
        sorts.add(Sort.Order.desc("createDate"));
        Pageable pageable = PageRequest.of(page, 10, Sort.by(sorts));
        return this.productRepository.findAll(pageable);
    }

    public Product getProduct(Integer id){
        Optional<Product> product = this.productRepository.findById(id);
        if(product.isPresent()){
            return product.get();
        } else {
            throw new DataNotFoundException("question not found");
        }
    }

    public void create(String name, Integer price, String description){
        Product product = new Product();
        product.setCreateDate(LocalDateTime.now());
        product.setDescription(description);
        product.setName(name);
        product.setPrice(price);
        
        this.productRepository.save(product);
    }

    public void delete(Integer id){
        this.productRepository.deleteById(id);
    }

    public void update(String name, Integer price, String description){
        
        Product product = new Product();
        product.setCreateDate(LocalDateTime.now());
        product.setDescription(description);
        product.setName(name);
        product.setPrice(price);

        this.productRepository.save(product);
    }
}
