package com.example.studentList.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "course")
public class Course {
    @Id
    @GeneratedValue
    private UUID id;

    private String courseName;
    private String code;

    @ManyToMany(mappedBy = "courses")
    private Set<Student> students;
}

