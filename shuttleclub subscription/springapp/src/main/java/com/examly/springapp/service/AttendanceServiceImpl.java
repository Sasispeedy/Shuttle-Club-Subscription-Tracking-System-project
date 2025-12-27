package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import com.examly.springapp.model.Attendance;
import com.examly.springapp.repository.AttendanceRepository;

@Service
public class AttendanceServiceImpl implements AttendanceService {
    private final AttendanceRepository repository;
    
    public AttendanceServiceImpl(AttendanceRepository repository) {
        this.repository = repository;
    }
    
    @Override
    public Attendance getById(Long id) {
        return repository.findById(id).orElse(null);
    }
}