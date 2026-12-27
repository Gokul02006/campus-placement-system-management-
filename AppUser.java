package com.campus.placement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="users")
public class AppUser {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank private String fullName;
    @Column(unique=true, nullable=false) @Email private String email;
    @Column(nullable=false) private String password;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private Role role;
    private String department;
    private Double cgpa;
    private String phone;

    public Long getId(){return id;}
    public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;}
    public Role getRole(){return role;} public void setRole(Role v){role=v;}
    public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
    public Double getCgpa(){return cgpa;} public void setCgpa(Double v){cgpa=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
}
