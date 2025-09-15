package org.serg.spring.sergkusapp.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "university_groups")
public class UniversityGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "group_id")
    private int groupId;

    @Column(name = "group_number", nullable = false, unique = true)
    private String groupNumber;

    @OneToMany(mappedBy = "universityGroup", cascade = CascadeType.ALL)
    private List<Student> students;


    public UniversityGroup() {}

    public UniversityGroup(String groupNumber) {
        this.groupNumber = groupNumber;
    }

    public int getGroupId() {
        return groupId;
    }

    public void setGroupId(int groupId) {
        this.groupId = groupId;
    }

    public String getGroupNumber() {
        return groupNumber;
    }

    public void setGroupNumber(String groupNumber) {
        this.groupNumber = groupNumber;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}

