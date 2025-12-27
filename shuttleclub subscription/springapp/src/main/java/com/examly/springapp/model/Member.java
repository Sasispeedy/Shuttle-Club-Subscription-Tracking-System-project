package com.examly.springapp.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long memberId;
    private String name;
    private String email;
    
    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL)
    private List<Membership> memberships;
    
    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL)
    private List<Attendance> attendances;
    
    @OneToOne(mappedBy = "member", cascade = CascadeType.ALL)
    private Payment payment;
    
    public Member() {
    }
    
    public Long getMemberId() {
        return memberId;
    }public Member(String name, String email) {
        this.name = name;
        this.email = email;
    }
   
    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    
}
