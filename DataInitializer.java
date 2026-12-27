package com.campus.placement.config;

import com.campus.placement.model.*;
import com.campus.placement.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean CommandLineRunner seedUsers(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            create(users,encoder,"Placement Admin","admin@campus.com","Admin@123",Role.ADMIN);
            create(users,encoder,"Demo Student","student@campus.com","Student@123",Role.STUDENT);
            create(users,encoder,"Demo Recruiter","recruiter@campus.com","Recruiter@123",Role.RECRUITER);
        };
    }
    private void create(UserRepository repo, PasswordEncoder enc, String name, String email, String pass, Role role) {
        if(!repo.existsByEmail(email)) {
            AppUser u=new AppUser(); u.setFullName(name); u.setEmail(email);
            u.setPassword(enc.encode(pass)); u.setRole(role);
            if(role==Role.STUDENT){u.setDepartment("CSE");u.setCgpa(8.0);}
            repo.save(u);
        }
    }
}
