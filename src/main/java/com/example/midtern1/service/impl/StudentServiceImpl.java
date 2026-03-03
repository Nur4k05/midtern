package com.example.midtern1.service.impl;


import com.example.midtern1.entity.Course;
import com.example.midtern1.entity.Student;
import com.example.midtern1.repository.CourseRepository;
import com.example.midtern1.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Transactional
public class StudentServiceImpl {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;


    public Student create(Student student) {
        return studentRepository.save(student);
    }

    public Student getById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }
    @Transactional
    public Student enroll(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId).orElseThrow();
        Course course = courseRepository.findById(courseId).orElseThrow();
        student.addCourse(course);
        return studentRepository.save(student);
    }

    public void deleteById(Long id) {
        studentRepository.deleteById(id);
    }
}
