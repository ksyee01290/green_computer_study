package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.dto.MemberUpdateDto;
import com.example.demo.entity.Comt;
import com.example.demo.entity.Member;
import com.example.demo.service.ComtService;
import com.example.demo.service.MemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/comt")
@RequiredArgsConstructor
@Controller
public class ComtController {
    private final MemberService memberService;
    private final ComtService comtService;

    @PostMapping("/create/{id}")
    public String create(Model model, @PathVariable("id") Integer id, @Valid MemberUpdateDto memberUpdateDto, BindingResult bindingResult){
        Member member = this.memberService.getMember(id);
        if(bindingResult.hasErrors()){
            model.addAttribute("member", member);
            return "member_detail";
        }
        this.comtService.create(member, memberUpdateDto.getContent());
        return String.format("redirect:/member/detail/%s", id);
    }

    @GetMapping("/delete/{id}")
    public String deleteComt(@PathVariable("id") Integer id){
        Comt comt = this.comtService.getComt(id);
        this.comtService.delete(comt);
        return String.format("redirect:/member/detail/%s", comt.getMember().getId());
    }

}
