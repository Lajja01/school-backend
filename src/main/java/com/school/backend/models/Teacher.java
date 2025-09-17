package com.school.backend.models;

import jakarta.persistence.*;

@Entity
@Table(name = "teachers")
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String subject;

    // store multiple classes as comma-separated string
    private String classes;

    @Column(name = "contact_details")
    private String contactDetails;

    // ----- Constructors -----
    public Teacher() {
    }

    public Teacher(String name, String subject, String classes, String contactDetails) {
        this.name = name;
        this.subject = subject;
        this.classes = classes;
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

    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getClasses() {
        return classes;
    }
    public void setClasses(String classes) {
        this.classes = classes;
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
        return "Teacher{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", subject='" + subject + '\'' +
                ", classes='" + classes + '\'' +
                ", contactDetails='" + contactDetails + '\'' +
                '}';
    }
}
