package com.examly.springapp.service;

import com.examly.springapp.model.Attendance;

public interface AttendanceService {
    Attendance getById(Long id);
}