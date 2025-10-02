package org.serg.spring.sergkusapp.service;

import org.serg.spring.sergkusapp.dto.UniversityGroupDto;

import java.util.List;

public interface UniversityGroupService {
    List<UniversityGroupDto> getAllUniverGroups();
    UniversityGroupDto getUniverGroupById(Long id);
    UniversityGroupDto saveUniverGroup(UniversityGroupDto universityGroupDto);
}
