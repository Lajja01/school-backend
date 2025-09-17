package com.school.backend.services;

import com.school.backend.models.Student;
import com.school.backend.models.Teacher;
import com.school.backend.repositories.StudentRepository;
import com.school.backend.repositories.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StatsService {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;

    public StatsService(StudentRepository studentRepository, TeacherRepository teacherRepository) {
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
    }

    public Map<String, Object> getStats() {
        Map<String, Object> stats = new HashMap<>();

        List<Student> students = studentRepository.findAll();
        List<Teacher> teachers = teacherRepository.findAll();

        // Total students & teachers
        int totalStudents = students.size();
        int totalTeachers = teachers.size();

        // Average class size
        Map<String, Integer> classCounts = new HashMap<>();
        for (Student s : students) {
            String classKey = s.getClassNumber() + s.getSection();
            classCounts.put(classKey, classCounts.getOrDefault(classKey, 0) + 1);
        }
        double avgClassSize = 0.0;
        if (!classCounts.isEmpty()) {
            avgClassSize = (double) totalStudents / classCounts.size();
        }

        // Most popular subject (taught across most classes)
        Map<String, Set<String>> subjectClasses = new HashMap<>();
        for (Teacher t : teachers) {
            String[] classList = t.getClasses().split(",");
            for (String cls : classList) {
                cls = cls.trim();
                subjectClasses.putIfAbsent(t.getSubject(), new HashSet<>());
                subjectClasses.get(t.getSubject()).add(cls);
            }
        }

        String mostPopularSubject = "N/A";
        int maxCount = 0;
        for (Map.Entry<String, Set<String>> entry : subjectClasses.entrySet()) {
            int count = entry.getValue().size();
            if (count > maxCount) {
                maxCount = count;
                mostPopularSubject = entry.getKey();
            }
        }

        // Fill response map
        stats.put("total_students", totalStudents);
        stats.put("total_teachers", totalTeachers);
        stats.put("average_class_size", avgClassSize);
        stats.put("most_popular_subject", mostPopularSubject);

        return stats;
    }
}
