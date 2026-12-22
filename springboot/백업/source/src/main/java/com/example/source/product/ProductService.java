package com.example.source.product;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

// import org.springframework.data.domain.Sort;
// import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.example.source.DataNotFoundException;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ProductService {
    private final ProductRepository productRepository;

    public List<Product> getList(){
        //아래와 같이 정렬도 가능
        //this.productRepository.findAll(Sort.by(Sort.Direction.DESC,"id"));
        return this.productRepository.findAllByOrderByIdDesc();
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
