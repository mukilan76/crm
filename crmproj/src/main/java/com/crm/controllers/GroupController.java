package com.crm.controllers;

import com.crm.models.GroupVo;
import com.crm.models.MemberVo;
import com.crm.models.ResponseVo;
import com.crm.services.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/group/v1/")
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;

    @PostMapping("/save")
    public ResponseVo saveGroup(@RequestBody GroupVo vo) {
        return groupService.saveGroup(vo);
    }
}
