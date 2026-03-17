package com.example.CourseRegistration.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.CourseRegistration.model.Student;
import com.example.CourseRegistration.repository.StudentRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

    Student student = studentRepository.findByUsername(username);

    if(student == null){
        throw new UsernameNotFoundException("User not found");
    }

    return User.builder()
            .username(student.getUsername())
            .password(student.getPassword())
            .authorities(
                    student.getRoles().stream()
                            .map(role -> "ROLE_" + role.getName())
                            .toArray(String[]::new)
            )
            .build();
    }
}