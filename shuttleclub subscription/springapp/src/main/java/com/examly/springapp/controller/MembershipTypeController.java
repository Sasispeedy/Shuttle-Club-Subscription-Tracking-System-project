package com.examly.springapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.service.MembershipTypeService;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {
  private final MembershipTypeService service;
  
  public MembershipTypeController(MembershipTypeService service){
    this.service = service;
  }
  
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public MembershipType create(@RequestBody MembershipType membershipType){
    return service.create(membershipType);
  }
  
  @PutMapping("/{id}")
  public ResponseEntity<MembershipType> update(@PathVariable Long id, @RequestBody MembershipType updated){
    MembershipType result = service.update(id, updated);
    return result != null ? ResponseEntity.ok(result) : ResponseEntity.notFound().build();
  }

  @GetMapping
  public List<MembershipType> getAll(){
    return service.getAll();
  }
  
  @GetMapping("/{id}")
  public ResponseEntity<MembershipType> getById(@PathVariable Long id){
    MembershipType result = service.getById(id);
    return result != null ? ResponseEntity.ok(result) : ResponseEntity.notFound().build();
  }
  
  @GetMapping("/price")
  public List<MembershipType> getByPriceRange(@RequestParam double min, @RequestParam double max){
    return service.getByPriceRange(min, max);
  }

  @GetMapping("/name/{name}")
  public ResponseEntity<?> getByName(@PathVariable String name){
    List<MembershipType> result = service.getByName(name);
    return result.isEmpty() ? 
      ResponseEntity.status(204).body("No membership types found") : 
      ResponseEntity.ok(result);
  }

  @GetMapping("/duration-greater/{duration}")
  public ResponseEntity<?> getByDurationGreaterThan(@PathVariable int duration){
    List<MembershipType> result = service.getByDurationGreaterThan(duration);
    return result.isEmpty() ? 
      ResponseEntity.status(204).body("No membership types found with duration greater than " + duration) : 
      ResponseEntity.ok(result);
  }

  @GetMapping("/price-less/{price}")
  public ResponseEntity<?> getByPriceLessThan(@PathVariable double price){
    List<MembershipType> result = service.getByPriceLessThan(price);
    return result.isEmpty() ? 
      ResponseEntity.status(204).body("No membership types found") : 
      ResponseEntity.ok(result);
  }
}