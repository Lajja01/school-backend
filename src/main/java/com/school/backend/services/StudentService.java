package com.school.backend.services;

import com.school.backend.models.Student;
import com.school.backend.repositories.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor Injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Fetch all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Fetch a single student by ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // Save a new student
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // Update existing student (no lambda)
    public Student updateStudent(Long id, Student updatedStudent) {
        Optional<Student> optionalStudent = studentRepository.findById(id);

        if (optionalStudent.isPresent()) {
            Student student = optionalStudent.get();
            student.setName(updatedStudent.getName());
            student.setClassNumber(updatedStudent.getClassNumber());
            student.setSection(updatedStudent.getSection());
            student.setRollNumber(updatedStudent.getRollNumber());
            student.setContactDetails(updatedStudent.getContactDetails());

            return studentRepository.save(student);
        } else {
            return null; // or throw a custom exception
        }
    }

    // Delete student
    public boolean deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
