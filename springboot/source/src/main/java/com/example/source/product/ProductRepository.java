package com.example.source.product;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer>{
    Product findByName(String name);
    Product findByNameAndPriceAndDescription(String name, Integer price, String description);
    List<Product> findByNameLike(String Name);
    List<Product> findAllByOrderByIdDesc();

    Page<Product> findAll(Pageable pageable);
}
