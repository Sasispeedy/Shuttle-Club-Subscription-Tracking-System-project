package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;

@Service
public class MembershipTypeServiceImpl implements MembershipTypeService {
    private final MembershipTypeRepository repository;
    
    public MembershipTypeServiceImpl(MembershipTypeRepository repository) {
        this.repository = repository;
    }
    
    @Override
    public MembershipType create(MembershipType membershipType) {
        return repository.save(membershipType);
    }
    
    @Override
    public MembershipType update(Long id, MembershipType membershipType) {
        return repository.findById(id).map(existing -> {
            existing.setTypeName(membershipType.getTypeName());
            existing.setPrice(membershipType.getPrice());
            existing.setDurationInMonths(membershipType.getDurationInMonths());
            return repository.save(existing);
        }).orElse(null);
    }
    
    @Override
    public List<MembershipType> getAll() {
        return repository.findAll();
    }
    
    @Override
    public MembershipType getById(Long id) {
        return repository.findById(id).orElse(null);
    }
    
    @Override
    public List<MembershipType> getByPriceRange(double min, double max) {
        return repository.findByPriceRange(min, max);
    }
    
    @Override
    public List<MembershipType> getByName(String name) {
        return repository.findByTypeNameContainingIgnoreCase(name);
    }
    
    @Override
    public List<MembershipType> getByDurationGreaterThan(int duration) {
        return repository.findByDurationGreaterThan(duration);
    }
    
    @Override
    public List<MembershipType> getByPriceLessThan(double price) {
        return repository.findByPriceLessThan(price);
    }
}