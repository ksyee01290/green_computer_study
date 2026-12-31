package com.example.myshop.member.service;

import java.util.Map;

import com.example.myshop.member.vo.MemberVO;

public interface MemberService {
	public MemberVO login(Map<?, ?>  loginMap) throws Exception;
	public void addMember(MemberVO memberVO) throws Exception;
	public String overlapped(String id) throws Exception;
}
