package org.serg.spring.sergkusapp.util;

import org.serg.spring.sergkusapp.dto.StudentDto;
import org.serg.spring.sergkusapp.dto.UniversityGroupDto;
import org.serg.spring.sergkusapp.entity.Student;

public class StudentMapperToDto {

    public static StudentDto convertToDto(Student student) {
        UniversityGroupDto groupDto = new UniversityGroupDto(
                student.getUniversityGroup().getGroupId(),
                student.getUniversityGroup().getGroupNumber()
        );

        StudentDto studentDto = new StudentDto(
                student.getStudentId(),
                student.getSurname(),
                groupDto
        );
        return studentDto;

    }

}
