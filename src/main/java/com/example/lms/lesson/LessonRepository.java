package com.example.lms.lesson;

import com.example.lms.course.CourseModule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
    List<Lesson> findByModule(CourseModule module);
}


