package org.serg.spring.sergkusapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "university_groups")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UniversityGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "group_id")
    private Long groupId;

    @Column(name = "group_number", nullable = false, unique = true)
    private String groupNumber;

    @OneToMany(mappedBy = "universityGroup", cascade = CascadeType.ALL)
    private List<Student> students;

}

