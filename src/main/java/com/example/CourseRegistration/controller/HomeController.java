package com.example.CourseRegistration.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.CourseRegistration.model.Course;
import com.example.CourseRegistration.repository.CourseRepository;
import com.example.CourseRegistration.service.CourseService;

@Controller
public class HomeController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private CourseRepository courseRepository;

    @GetMapping({"/","/home"})
    public String home(Model model,
                       @RequestParam(defaultValue = "0") int page){

        Page<Course> courses = courseService.getAllCourses(page);

        model.addAttribute("courses", courses);

        return "home";
    }

    @GetMapping("/search")
    public String search(@RequestParam String keyword,
                         Model model){

        model.addAttribute("courses",
                courseRepository.findByNameContaining(keyword,
                        org.springframework.data.domain.PageRequest.of(0,5)));

        return "home";
    }
}