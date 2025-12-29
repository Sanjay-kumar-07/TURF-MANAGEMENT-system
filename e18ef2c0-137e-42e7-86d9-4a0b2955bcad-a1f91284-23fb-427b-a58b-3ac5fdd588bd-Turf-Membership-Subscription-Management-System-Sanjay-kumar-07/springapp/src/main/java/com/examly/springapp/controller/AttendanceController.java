package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    @GetMapping("/{attendanceId}")
    public String getAttendanceById(@PathVariable int attendanceId) {
        return "Attendance ID: " + attendanceId;
    }
}
