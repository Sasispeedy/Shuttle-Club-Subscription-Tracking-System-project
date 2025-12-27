package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import com.examly.springapp.model.Attendance;
import com.examly.springapp.service.AttendanceService;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {
    private final AttendanceService service;
    
    public AttendanceController(AttendanceService service) {
        this.service = service;
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Attendance> getAttendance(@PathVariable Long id){
        Attendance result = service.getById(id);
        return result != null ? ResponseEntity.ok(result) : ResponseEntity.notFound().build();
    }
}
