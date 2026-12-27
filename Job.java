package com.campus.placement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
public class Job {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank private String title;
    @NotBlank private String company;
    @Column(length=3000) private String description;
    private String location;
    private String packageLpa;
    private Double minimumCgpa;
    private LocalDate deadline;
    @ManyToOne(optional=false) private AppUser recruiter;

    public Long getId(){return id;}
    public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public String getCompany(){return company;} public void setCompany(String v){company=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getLocation(){return location;} public void setLocation(String v){location=v;}
    public String getPackageLpa(){return packageLpa;} public void setPackageLpa(String v){packageLpa=v;}
    public Double getMinimumCgpa(){return minimumCgpa;} public void setMinimumCgpa(Double v){minimumCgpa=v;}
    public LocalDate getDeadline(){return deadline;} public void setDeadline(LocalDate v){deadline=v;}
    public AppUser getRecruiter(){return recruiter;} public void setRecruiter(AppUser v){recruiter=v;}
}
