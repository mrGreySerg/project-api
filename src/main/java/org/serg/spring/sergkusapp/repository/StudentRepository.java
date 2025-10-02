package org.serg.spring.sergkusapp.repository;

import org.hibernate.annotations.Parameter;
import org.serg.spring.sergkusapp.dto.StudentDto;
import org.serg.spring.sergkusapp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Student findStudentByStudentId(Long studentId);

}
