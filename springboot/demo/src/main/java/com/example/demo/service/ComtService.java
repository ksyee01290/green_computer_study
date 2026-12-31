package com.example.demo.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Comt;
import com.example.demo.entity.Member;
import com.example.demo.exception.DataNotFoundException;
import com.example.demo.repository.ComtRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ComtService {
    private final ComtRepository comtRepsoitory;
    
    public void create(Member member, String content){
        Comt comt = new Comt();
        comt.setContent(content);
        comt.setMember(member);
        this.comtRepsoitory.save(comt);
    }

    public Comt getComt(Integer id){
        Optional<Comt> comt = this.comtRepsoitory.findById(id);
        if(comt.isPresent()){
            return comt.get();
        } else {
            throw new DataNotFoundException("comt not found");
        }
    }

    public void modify(Comt comt, String content){
        comt.setContent(content);
        this.comtRepsoitory.save(comt);
    }

    public void delete(Comt comt){
        this.comtRepsoitory.delete(comt);
    }

}
