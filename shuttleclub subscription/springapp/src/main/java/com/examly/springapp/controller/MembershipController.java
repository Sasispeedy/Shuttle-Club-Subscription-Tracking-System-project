package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import com.examly.springapp.model.Membership;
import com.examly.springapp.service.MembershipService;

@RestController
@RequestMapping("/membership")
public class MembershipController {
    private final MembershipService service;
    
    public MembershipController(MembershipService service) {
        this.service = service;
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Membership> getMembership(@PathVariable Long id){
        Membership result = service.getById(id);
        return result != null ? ResponseEntity.ok(result) : ResponseEntity.notFound().build();
    }
}
