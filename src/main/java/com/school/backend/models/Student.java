package com.school.backend.models;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "class_number")
    private String classNumber;

    private String section;

    @Column(name = "roll_number")
    private Integer rollNumber;

    @Column(name = "contact_details")
    private String contactDetails;

    // ----- Constructors -----
    public Student() {
    }

    public Student(String name, String classNumber, String section, Integer rollNumber, String contactDetails) {
        this.name = name;
        this.classNumber = classNumber;
        this.section = section;
        this.rollNumber = rollNumber;
        this.contactDetails = contactDetails;
    }

    // ----- Getters & Setters -----
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getClassNumber() {
        return classNumber;
    }
    public void setClassNumber(String classNumber) {
        this.classNumber = classNumber;
    }

    public String getSection() {
        return section;
    }
    public void setSection(String section) {
        this.section = section;
    }

    public Integer getRollNumber() {
        return rollNumber;
    }
    public void setRollNumber(Integer rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getContactDetails() {
        return contactDetails;
    }
    public void setContactDetails(String contactDetails) {
        this.contactDetails = contactDetails;
    }

    // ----- toString -----
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", classNumber='" + classNumber + '\'' +
                ", section='" + section + '\'' +
                ", rollNumber=" + rollNumber +
                ", contactDetails='" + contactDetails + '\'' +
                '}';
    }
}
