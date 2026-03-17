package com.example.CourseRegistration.controller;

import java.security.Principal;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.CourseRegistration.model.Course;
import com.example.CourseRegistration.model.Enrollment;
import com.example.CourseRegistration.model.Student;
import com.example.CourseRegistration.service.CourseService;
import com.example.CourseRegistration.service.EnrollmentService;
import com.example.CourseRegistration.service.StudentService;

@Controller
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private StudentService studentService;

    // ================= ENROLL =================
    @GetMapping("/enroll/{courseId}")
    public String enroll(@PathVariable Long courseId, Principal principal){

        // 👉 chưa login → về login
        if(principal == null){
            return "redirect:/login";
        }

        // 👉 lấy student đang login
        Student student =
                studentService.findByUsername(principal.getName());

        // 👉 lấy course
        Course course =
                courseService.getCourseById(courseId);

        // 👉 nếu course không tồn tại
        if(course == null){
            return "redirect:/home";
        }

        // 👉 kiểm tra đã đăng ký chưa
        if(enrollmentService.exists(student, course)){
            return "redirect:/home?error=exists";
        }

        // 👉 tạo enrollment
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollDate(LocalDate.now());

        // 👉 lưu
        enrollmentService.enroll(enrollment);

        // 👉 chuyển sang my-courses
        return "redirect:/my-courses";
    }

    // ================= MY COURSES =================
    @GetMapping("/my-courses")
    public String myCourses(Model model, Principal principal){

        // 👉 chưa login
        if(principal == null){
            return "redirect:/login";
        }

        // 👉 lấy student
        Student student =
                studentService.findByUsername(principal.getName());

        // 👉 lấy danh sách course đã đăng ký
        model.addAttribute("courses",
                enrollmentService.getCoursesByStudent(student));

        return "my-courses";
    }
}