package com.crm.controllers;

import com.crm.models.MemberVo;
import com.crm.models.ResponseVo;
import com.crm.repositories.MemberRepository;
import com.crm.services.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/member/v1/")
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @PostMapping("/save")
    public ResponseVo saveMember(@RequestBody MemberVo vo) {
        return memberService.saveMember(vo);
    }
}
