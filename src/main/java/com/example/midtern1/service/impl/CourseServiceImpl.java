package com.example.midtern1.service.impl;

import com.example.midtern1.entity.Course;
import com.example.midtern1.entity.Lesson;
import com.example.midtern1.repository.CourseRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Transactional
public class CourseServiceImpl  {

    private final CourseRepository courseRepository;


    public Course getCourse(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }


    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }


    public Course updateCourse(Long id, Course updatedCourse) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setTitle(updatedCourse.getTitle());
        course.setCredits(updatedCourse.getCredits());

        return course;
    }

    public Course addLesson(Long courseId, Lesson lesson) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.addLesson(lesson);

        return course;
    }
}