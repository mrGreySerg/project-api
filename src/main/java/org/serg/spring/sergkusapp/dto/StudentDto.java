package org.serg.spring.sergkusapp.dto;

import lombok.Data;
import org.serg.spring.sergkusapp.entity.UniversityGroup;

@Data
public class StudentDto {
    private final Long studentId;
    private final String surname;
    private final UniversityGroupDto universityGroupDto;
}
