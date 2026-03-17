package com.example.CourseRegistration.controller;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.CourseRegistration.model.Role;
import com.example.CourseRegistration.model.Student;
import com.example.CourseRegistration.repository.RoleRepository;
import com.example.CourseRegistration.service.StudentService;

@Controller
public class AuthController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @GetMapping("/register")
    public String registerForm(Model model){
        model.addAttribute("student", new Student());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute Student student){

        student.setPassword(passwordEncoder.encode(student.getPassword()));

       Role role = roleRepository.findByName("STUDENT");

        if(role == null){
            throw new RuntimeException("Role STUDENT not found");
        }

        student.setRoles(Set.of(role));

        studentService.save(student);

        return "redirect:/login";
    }
}