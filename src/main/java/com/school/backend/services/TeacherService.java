package com.school.backend.services;

import com.school.backend.models.Teacher;
import com.school.backend.repositories.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;

    // Constructor Injection
    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    // Fetch all teachers
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    // Fetch a single teacher by ID
    public Optional<Teacher> getTeacherById(Long id) {
        return teacherRepository.findById(id);
    }

    // Save a new teacher
    public Teacher addTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    // Update existing teacher (no lambda)
    public Teacher updateTeacher(Long id, Teacher updatedTeacher) {
        Optional<Teacher> optionalTeacher = teacherRepository.findById(id);

        if (optionalTeacher.isPresent()) {
            Teacher teacher = optionalTeacher.get();
            teacher.setName(updatedTeacher.getName());
            teacher.setSubject(updatedTeacher.getSubject());
            teacher.setClasses(updatedTeacher.getClasses());
            teacher.setContactDetails(updatedTeacher.getContactDetails());

            return teacherRepository.save(teacher);
        } else {
            return null; // or throw a custom exception
        }
    }

    // Delete teacher
    public boolean deleteTeacher(Long id) {
        if (teacherRepository.existsById(id)) {
            teacherRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
