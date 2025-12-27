package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.MembershipType;

public interface MembershipTypeService {
    MembershipType create(MembershipType membershipType);
    MembershipType update(Long id, MembershipType membershipType);
    List<MembershipType> getAll();
    MembershipType getById(Long id);
    List<MembershipType> getByPriceRange(double min, double max);
    List<MembershipType> getByName(String name);
    List<MembershipType> getByDurationGreaterThan(int duration);
    List<MembershipType> getByPriceLessThan(double price);
}