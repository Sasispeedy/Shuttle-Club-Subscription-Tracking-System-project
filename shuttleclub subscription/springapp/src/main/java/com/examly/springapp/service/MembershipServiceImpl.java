package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import com.examly.springapp.model.Membership;
import com.examly.springapp.repository.MembershipRepository;

@Service
public class MembershipServiceImpl implements MembershipService {
    private final MembershipRepository repository;
    
    public MembershipServiceImpl(MembershipRepository repository) {
        this.repository = repository;
    }
    
    @Override
    public Membership getById(Long id) {
        return repository.findById(id).orElse(null);
    }
}