package org.serg.spring.sergkusapp.service;

import org.serg.spring.sergkusapp.dto.StudentDto;
import org.serg.spring.sergkusapp.entity.Student;
import org.serg.spring.sergkusapp.entity.UniversityGroup;
import org.serg.spring.sergkusapp.repository.StudentRepository;
import org.serg.spring.sergkusapp.repository.UniversityGroupRepository;
import org.serg.spring.sergkusapp.util.StudentMapperToDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        List<StudentDto> studentDtos = students.stream()
                .map(student -> StudentMapperToDto.convertToDto(student))
                .toList();
        return studentDtos;
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findStudentByStudentId(id);
        return StudentMapperToDto.convertToDto(student);
    }

    @Override
    public StudentDto saveStudent(StudentDto studentDto) {
        Student student = new Student();
        student.setSurname(studentDto.getSurname());

        UniversityGroup universityGroup = new UniversityGroup();
        universityGroup.setGroupNumber(studentDto.getUniversityGroupDto().getGroupNumber());

        student.setUniversityGroup(universityGroup);
        Student savingStudent = studentRepository.save(student);

        return StudentMapperToDto.convertToDto(savingStudent);

    }

}
