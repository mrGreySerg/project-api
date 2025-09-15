package org.serg.spring.sergkusapp.controller;

import org.serg.spring.sergkusapp.entity.Student;
import org.serg.spring.sergkusapp.entity.UniversityGroup;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping(path = "/test")
public class GroupController {


    @GetMapping(path = "/groups")
    public UniversityGroup getGroup(
            @RequestParam int id,
            @RequestParam(required = false, defaultValue = "Unname") String name) {
        System.out.printf("groupId: %d, groupName: %s",
                id, name);
        UniversityGroup group = new UniversityGroup();
        group.setGroupId(id);
        group.setGroupNumber(name);
        return group;
    }

    @GetMapping(path = "/student/{id}/{name}")
    public Student getStudent(
            @PathVariable int id,
            @PathVariable String name) {
        System.out.println("Path variable is " + id + ". Name is " + name);
        UniversityGroup group = new UniversityGroup();
        group.setGroupId(1);
        group.setGroupNumber("A-1");

        Student student = new Student();
        student.setSurname(name);
        student.setStudentId(id);
        student.setUniversityGroup(group);
        return student;

    }

    @GetMapping(path = "/{id}")
    public UniversityGroup getAnotherGroup(
            @PathVariable int id,
            @RequestParam String name) {
        System.out.printf("group id: %d, name: %s",
                id, name);
        UniversityGroup group = new UniversityGroup();
        group.setGroupId(id);
        group.setGroupNumber(name);
        return group;
    }

    @PostMapping(path = "/groups")
    public UniversityGroup createGroup(@RequestBody UniversityGroup group) {
        group.setGroupNumber("CC-01");
        return group;
    }


}





