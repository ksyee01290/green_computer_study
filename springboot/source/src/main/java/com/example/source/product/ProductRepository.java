package com.example.source.product;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Integer>{
    Product findByName(String name);
    Product findByNameAndPriceAndDescription(String name, Integer price, String description);
    List<Product> findByNameLike(String Name);
    Page<Product> findAll(Pageable pageable);
    Page<Product> findAll(Specification<Product> spec, Pageable pageable);

    @Query("select "
        + "distinct q "
        + "from Product q "
        + "left outer join SiteUser u1 on q.author=u1 "
        + "left outer join Review a on a.product=q "
        + "left outer join SiteUser u2 on a.author=u2 "
        + "where "
        + "q.name like %:kw% "
        + "or q.description like %:kw% "
        + "or u1.username like %:kw% "
        + "or a.content like %:kw% "
        + "or u2.username like %:kw% ")
    Page<Product> findAllByKeyword(@Param("kw") String kw, Pageable pageable);
}
