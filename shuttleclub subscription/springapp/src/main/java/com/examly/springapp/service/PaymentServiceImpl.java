package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import com.examly.springapp.model.Payment;
import com.examly.springapp.repository.PaymentRepository;

@Service
public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository repository;
    
    public PaymentServiceImpl(PaymentRepository repository) {
        this.repository = repository;
    }
    
    @Override
    public Payment getById(Long id) {
        return repository.findById(id).orElse(null);
    }
}