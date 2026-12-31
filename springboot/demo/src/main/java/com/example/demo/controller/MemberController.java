package com.example.demo.controller;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.dto.MemberCreateDto;
import com.example.demo.dto.MemberUpdateDto;
import com.example.demo.entity.Member;
import com.example.demo.service.MemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RequestMapping("/member")
@RequiredArgsConstructor
@Controller
public class MemberController {
    private final MemberService memberService;

    @GetMapping("/create")
    public String create(MemberCreateDto memberCreateDto){
        return "member_form";
    }

    @PostMapping("/create")
    public String createMember(@Valid MemberCreateDto memberCreateDto, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "member_form";
        }
        this.memberService.create(memberCreateDto.getUsername(),memberCreateDto.getEmail(),memberCreateDto.getBio());
        return "redirect:/member/list";
    }

    @GetMapping("/list")
    public String list(Model model, @RequestParam(value = "page", defaultValue = "0") Integer page, @RequestParam(value = "kw", defaultValue = "") String kw){
        Page<Member> paging = this.memberService.getList(page, kw);
        model.addAttribute("paging", paging);
        model.addAttribute("kw", kw);
        return "member_list";
    }

    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable Integer id, MemberUpdateDto memberUpdateDto){
        Member member = this.memberService.getMember(id);
        model.addAttribute("member", member);
        return "member_detail";
    }

    @GetMapping("/modify/{id}")
    public String memberModify(MemberCreateDto memberCreateDto, @PathVariable("id") Integer id) {

        Member member = this.memberService.getMember(id);

        memberCreateDto.setUsername(member.getUsername());
        memberCreateDto.setEmail(member.getEmail());
        memberCreateDto.setBio(member.getBio());

        return "member_form";
    }

    @PostMapping("/modify/{id}")
    public String memberModify(@Valid MemberCreateDto memberCreateDto, BindingResult bindingResult, @PathVariable("id") Integer id) {
        if (bindingResult.hasErrors()) {
            return "member_form";
        }
        Member member = this.memberService.getMember(id);

        this.memberService.modify(member, memberCreateDto.getUsername(), memberCreateDto.getEmail(), memberCreateDto.getBio());
        return String.format("redirect:/member/detail/%s", id);
    }

    @GetMapping("/delete/{id}")
    public String deletMember(@PathVariable("id") Integer id){
        Member member = this.memberService.getMember(id);
        this.memberService.delete(member);
        return "redirect:/member/list";
    }
}
