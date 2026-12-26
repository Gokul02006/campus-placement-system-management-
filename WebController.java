package com.campus.placement.controller;

import com.campus.placement.model.*;
import com.campus.placement.repository.*;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;

@Controller
public class WebController {
    private final UserRepository users; private final JobRepository jobs;
    private final ApplicationRepository applications; private final PasswordEncoder encoder;
    public WebController(UserRepository u, JobRepository j, ApplicationRepository a, PasswordEncoder e){
        users=u;jobs=j;applications=a;encoder=e;
    }
    @GetMapping("/") public String home(){return "redirect:/login";}
    @GetMapping("/login") public String login(){return "login";}
    @GetMapping("/register") public String registerForm(Model m){m.addAttribute("user",new AppUser());return "register";}
    @PostMapping("/register") public String register(@Valid @ModelAttribute("user") AppUser user, BindingResult br, Model m){
        if(users.existsByEmail(user.getEmail())) br.rejectValue("email","duplicate","Email already registered");
        if(br.hasErrors()) return "register";
        user.setRole(Role.STUDENT); user.setPassword(encoder.encode(user.getPassword()));
        users.save(user); return "redirect:/login?registered";
    }
    @GetMapping("/dashboard") public String dashboard(Authentication auth, Model m){
        AppUser user=users.findByEmail(auth.getName()).orElseThrow();
        m.addAttribute("user",user);
        if(user.getRole()==Role.ADMIN){
            m.addAttribute("studentCount",users.findAll().stream().filter(x->x.getRole()==Role.STUDENT).count());
            m.addAttribute("jobCount",jobs.count()); m.addAttribute("applicationCount",applications.count());
            return "admin-dashboard";
        }
        if(user.getRole()==Role.RECRUITER){
            m.addAttribute("jobs",jobs.findByRecruiterIdOrderByIdDesc(user.getId()));
            m.addAttribute("applications",applications.findByJobRecruiterIdOrderByAppliedAtDesc(user.getId()));
            return "recruiter-dashboard";
        }
        m.addAttribute("jobs",jobs.findAllByOrderByDeadlineAsc());
        m.addAttribute("applications",applications.findByStudentIdOrderByAppliedAtDesc(user.getId()));
        return "student-dashboard";
    }
    @GetMapping("/student/jobs") public String studentJobs(Model m, Authentication auth){
        AppUser student=current(auth); m.addAttribute("jobs",jobs.findAllByOrderByDeadlineAsc());
        m.addAttribute("applications",applications.findByStudentIdOrderByAppliedAtDesc(student.getId())); return "student-jobs";
    }
    @PostMapping("/student/apply/{id}") public String apply(@PathVariable Long id, Authentication auth, RedirectAttributes ra){
        AppUser student=current(auth); Job job=jobs.findById(id).orElseThrow();
        if(job.getDeadline()!=null && job.getDeadline().isBefore(LocalDate.now())) {ra.addFlashAttribute("error","Application deadline has passed.");return "redirect:/student/jobs";}
        if(student.getCgpa()!=null && job.getMinimumCgpa()!=null && student.getCgpa()<job.getMinimumCgpa()){ra.addFlashAttribute("error","You do not meet the CGPA requirement.");return "redirect:/student/jobs";}
        if(!applications.existsByStudentIdAndJobId(student.getId(),job.getId())){
            JobApplication a=new JobApplication();a.setStudent(student);a.setJob(job);applications.save(a);
            ra.addFlashAttribute("success","Application submitted successfully.");
        } else ra.addFlashAttribute("error","You have already applied for this job.");
        return "redirect:/student/jobs";
    }
    @GetMapping("/recruiter/jobs/new") public String newJob(Model m){m.addAttribute("job",new Job());return "job-form";}
    @PostMapping("/recruiter/jobs") public String createJob(@Valid @ModelAttribute Job job, BindingResult br, Authentication auth){
        if(br.hasErrors()) return "job-form";
        job.setRecruiter(current(auth));jobs.save(job);return "redirect:/dashboard";
    }
    @PostMapping("/recruiter/application/{id}/status") public String updateStatus(@PathVariable Long id,@RequestParam String status,Authentication auth,RedirectAttributes ra){
        if(!java.util.List.of("SHORTLISTED","REJECTED","SELECTED").contains(status)) {ra.addFlashAttribute("error","Invalid status.");return "redirect:/dashboard";}
        JobApplication app=applications.findByIdAndJobRecruiterId(id,current(auth).getId()).orElseThrow();
        app.setStatus(status);applications.save(app);return "redirect:/dashboard";
    }
    @GetMapping("/admin/users") public String users(Model m){m.addAttribute("users",users.findAll());return "admin-users";}
    private AppUser current(Authentication auth){return users.findByEmail(auth.getName()).orElseThrow();}
}
