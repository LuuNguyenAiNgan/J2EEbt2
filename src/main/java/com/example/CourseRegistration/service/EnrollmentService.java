package com.example.CourseRegistration.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CourseRegistration.model.Course;
import com.example.CourseRegistration.model.Enrollment;
import com.example.CourseRegistration.model.Student;
import com.example.CourseRegistration.repository.EnrollmentRepository;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public void enroll(Enrollment enrollment){
        enrollmentRepository.save(enrollment);
    }

    public List<Course> getCoursesByStudent(Student student){
    return enrollmentRepository.findByStudent(student)
            .stream()
            .map(Enrollment::getCourse)
            .toList();
}
    public boolean exists(Student student, Course course){
        return enrollmentRepository.existsByStudentAndCourse(student, course);
    }

}