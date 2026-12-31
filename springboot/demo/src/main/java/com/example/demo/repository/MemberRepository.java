package com.example.demo.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Member;

public interface MemberRepository extends JpaRepository<Member, Integer>{
    Member findByUsername(String username);
    List<Member> findByUsernameLike(String username);
    Page<Member> findAll(Pageable pageable);
    Page<Member> findAll(Specification<Member> spec, Pageable pageable);
}
