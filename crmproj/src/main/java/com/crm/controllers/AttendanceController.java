package com.crm.controllers;

import com.crm.models.AttendanceVo;
import com.crm.models.ResponseVo;
import com.crm.services.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/attendance/v1/")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping
    public ResponseVo saveAttendance(@RequestBody AttendanceVo vo){
        return attendanceService.saveAttendance(vo);
    }
}
