package com.example.CourseRegistration.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.CourseRegistration.model.Course;
import com.example.CourseRegistration.repository.CourseRepository;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public Page<Course> getAllCourses(int page){
        return courseRepository.findAll(PageRequest.of(page,5));
    }

    public Course getCourseById(Long id){
        return courseRepository.findById(id).orElse(null);
    }

    public void save(Course course){
        courseRepository.save(course);
    }

    public void delete(Long id){
        courseRepository.deleteById(id);
    }

}