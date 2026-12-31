package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Member;
import com.example.demo.exception.DataNotFoundException;
import com.example.demo.repository.MemberRepository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class MemberService {
    private final MemberRepository memberRepository;

    private Specification<Member> search(String kw){
        return new Specification<>(){
            private static final long serialVersionUID = 1L;

            @Override
            public Predicate toPredicate(Root<Member> q, CriteriaQuery<?> query, CriteriaBuilder cb){
                query.distinct(true);
                return cb.or(cb.like(q.get("username"), "%" + kw + "%")); // 제목만 겸색
            }
        };
    }
    
    public Member create(String username, String email, String bio){
        Member user = new Member();
        user.setUsername(username);
        user.setEmail(email);
        user.setBio(bio);
        this.memberRepository.save(user);
        return user;
    }
    public void modify(Member member, String username, String email, String bio){
        member.setUsername(username);
        member.setEmail(email);
        member.setBio(bio);
        this.memberRepository.save(member);
    }
    
    public Page<Member> getList(Integer page, String kw){
        List<Sort.Order> sorts = new ArrayList<>();
        sorts.add(Sort.Order.desc("id"));
        Pageable pageable = PageRequest.of(page, 10, Sort.by(sorts));
        Specification<Member> spec = search(kw);
        return this.memberRepository.findAll(spec, pageable);
    }

    public Member getMember(Integer id){
        Optional<Member> member = this.memberRepository.findById(id);
        if(member.isPresent()){
            return member.get();
        } else {
            throw new DataNotFoundException("member not found");
        }
    }

    public void delete(Member member){
        this.memberRepository.delete(member);
    }
    
}
