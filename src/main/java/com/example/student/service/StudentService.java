package com.example.student.service;

import com.example.student.entity.Student;

import org.springframework.data.domain.Page;

public interface StudentService {

    Student saveStudent(Student student);

    Student updateStudent(Long id, Student student);

    void deleteStudent(Long id);

    Student getStudent(Long id);

    Page<Student> getStudents(
            String search,
            int page,
            int size
    );
}			