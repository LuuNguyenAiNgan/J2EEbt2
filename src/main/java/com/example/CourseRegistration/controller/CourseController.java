package com.example.CourseRegistration.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.CourseRegistration.model.Course;
import com.example.CourseRegistration.service.CourseService;

@Controller
@RequestMapping("/admin/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    public String listCourses(Model model){

        model.addAttribute("courses",
                courseService.getAllCourses(0));

        return "admin/course-list";
    }

    @GetMapping("/create")
    public String createForm(Model model){

        model.addAttribute("course", new Course());

        return "admin/course-form";
    }

    @PostMapping("/save")
    public String saveCourse(@ModelAttribute Course course){

        courseService.save(course);

        return "redirect:/admin/courses";
    }

    @GetMapping("/edit/{id}")
    public String editCourse(@PathVariable Long id,
                             Model model){

        model.addAttribute("course",
                courseService.getCourseById(id));

        return "admin/course-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable Long id){

        courseService.delete(id);

        return "redirect:/admin/courses";
    }
}