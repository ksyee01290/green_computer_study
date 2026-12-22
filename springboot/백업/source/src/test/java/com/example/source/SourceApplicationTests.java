package com.example.source;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.source.product.Product;
import com.example.source.product.ProductRepository;

@SpringBootTest
class SourceApplicationTests {

	@Autowired
	private ProductRepository productRepository;

	@Test
	void testJpa() {
		Product p1 = new Product();
		p1.setName("왕감자");
		p1.setPrice(12000);
		p1.setDescription("대홍단 왕감자");
		p1.setCreateDate(LocalDateTime.now());
		this.productRepository.save(p1);
	}

}
