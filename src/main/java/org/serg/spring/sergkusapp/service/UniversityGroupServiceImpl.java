package org.serg.spring.sergkusapp.service;

import org.serg.spring.sergkusapp.dto.UniversityGroupDto;
import org.serg.spring.sergkusapp.entity.UniversityGroup;
import org.serg.spring.sergkusapp.repository.UniversityGroupRepository;
import org.serg.spring.sergkusapp.util.UniversityGroupMapperToDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UniversityGroupServiceImpl implements UniversityGroupService {

    private final UniversityGroupRepository universityGroupRepository;

    @Autowired
    public UniversityGroupServiceImpl(UniversityGroupRepository universityGroupRepository) {
        this.universityGroupRepository = universityGroupRepository;
    }

    @Override
    public List<UniversityGroupDto> getAllUniverGroups() {
        List<UniversityGroup> universityGroups = universityGroupRepository.findAll();
        return universityGroups.stream().map(group ->
                        UniversityGroupMapperToDto.convertToDto(group))
                .toList();
    }

    @Override
    public UniversityGroupDto getUniverGroupById(Long id) {
        UniversityGroup universityGroup =
                universityGroupRepository.findUniversityGroupsByGroupId(id);
        return UniversityGroupMapperToDto.convertToDto(universityGroup);

    }

    @Override
    public UniversityGroupDto saveUniverGroup(UniversityGroupDto universityGroupDto) {
        UniversityGroup universityGroup = new UniversityGroup();
        universityGroup.setGroupNumber(universityGroupDto.getGroupNumber());
        universityGroupRepository.save(universityGroup);
        return UniversityGroupMapperToDto.convertToDto(universityGroup);
    }

}
