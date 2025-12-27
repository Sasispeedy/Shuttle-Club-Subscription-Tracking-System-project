package com.examly.springapp.service;

import com.examly.springapp.model.Membership;

public interface MembershipService {
    Membership getById(Long id);
}