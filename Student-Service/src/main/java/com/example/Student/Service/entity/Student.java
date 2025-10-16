package com.example.Student.Service.entity;

import jakarta.persistence.*;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String rollNo;
    private String course;

    @Column(name = "assigned_professor_id")
    private Long assignedProfessorId;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public Long getAssignedProfessorId() { return assignedProfessorId; }
    public void setAssignedProfessorId(Long assignedProfessorId) { this.assignedProfessorId = assignedProfessorId; }
}
