package com.school.backend.services;

import com.school.backend.models.Student;
import com.school.backend.models.Teacher;
import com.school.backend.repositories.StudentRepository;
import com.school.backend.repositories.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DashboardService {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;

    public DashboardService(StudentRepository studentRepository, TeacherRepository teacherRepository) {
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
    }

    public Map<String, Object> getDashboardData() {
        Map<String, Object> dashboard = new HashMap<>();

        List<Student> students = studentRepository.findAll();
        List<Teacher> teachers = teacherRepository.findAll();

        // Count students per class+section (example: 10 + A = 10A)
        Map<String, Integer> studentCount = new HashMap<>();
        for (Student s : students) {
            String classKey = s.getClassNumber() + s.getSection(); // "10A"
            studentCount.put(classKey, studentCount.getOrDefault(classKey, 0) + 1);
        }

        // Assign teachers to classes (classes stored as "10A,10B")
        Map<String, List<Map<String, String>>> teacherSubjects = new HashMap<>();
        for (Teacher t : teachers) {
            String[] classList = t.getClasses().split(",");
            for (String cls : classList) {
                String classKey = cls.trim(); // remove spaces
                teacherSubjects.putIfAbsent(classKey, new ArrayList<>());

                Map<String, String> subjectTeacher = new HashMap<>();
                subjectTeacher.put("subject", t.getSubject());
                subjectTeacher.put("teacher", t.getName());

                teacherSubjects.get(classKey).add(subjectTeacher);
            }
        }

        // Build dashboard response
        for (String classKey : studentCount.keySet()) {
            Map<String, Object> classData = new HashMap<>();
            classData.put("class", classKey);
            classData.put("subjects", teacherSubjects.getOrDefault(classKey, new ArrayList<>()));
            classData.put("total_students", studentCount.get(classKey));

            dashboard.put(classKey + "_id", classData);
        }

        return dashboard;
    }
}
