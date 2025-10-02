package org.serg.spring.sergkusapp.service;

import org.serg.spring.sergkusapp.dto.StudentDto;

import java.util.List;

public interface StudentService {

    List<StudentDto> getAllStudents();
    StudentDto getStudentById(Long id);
    StudentDto saveStudent(StudentDto studentDto);

}
