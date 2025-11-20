package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.*;

@RestController
public class MemberController {
	
	@Autowired
	MemberRepository memberRepo;
	
	@GetMapping("/create")
	public ResponseEntity<Member> create(){
		Member m1=new Member("A","AA","AAA","AAAA","AAAAAA");
		memberRepo.save(m1);
		return ResponseEntity.ok(m1);
	}
	
}
