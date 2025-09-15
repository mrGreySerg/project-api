package org.serg.spring.sergkusapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private int studentId;

    @Column(name = "surname", nullable = false)
    private String surname;


    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "university_groups_id", nullable = false)
    private UniversityGroup universityGroup;

    public Student() {
    }

    public Student(String surname, UniversityGroup universityGroup) {
        this.surname = surname;
        this.universityGroup = universityGroup;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public UniversityGroup getUniversityGroup() {
        return universityGroup;
    }

    public void setUniversityGroup(UniversityGroup universityGroup) {
        this.universityGroup = universityGroup;
    }
}


