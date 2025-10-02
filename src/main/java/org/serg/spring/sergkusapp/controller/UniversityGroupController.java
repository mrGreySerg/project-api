package org.serg.spring.sergkusapp.controller;

import org.serg.spring.sergkusapp.dto.UniversityGroupDto;
import org.serg.spring.sergkusapp.service.UniversityGroupService;
import org.serg.spring.sergkusapp.service.UniversityGroupServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/groups")
public class UniversityGroupController {

    private final UniversityGroupService universityGroupService;

    @Autowired
    public UniversityGroupController(UniversityGroupService universityGroupService) {
        this.universityGroupService = universityGroupService;
    }

    @GetMapping
    public List<UniversityGroupDto> getAllUniverGroups() {
        return universityGroupService.getAllUniverGroups();
    }

    @GetMapping(path = "/{id}")
    public UniversityGroupDto getUniverGroupById(@PathVariable Long id) {
        return universityGroupService.getUniverGroupById(id);
    }

    @PostMapping
    public UniversityGroupDto saveUniverGroup(@RequestBody UniversityGroupDto universityGroupDto) {
       return universityGroupService.saveUniverGroup(universityGroupDto);
    }


}
