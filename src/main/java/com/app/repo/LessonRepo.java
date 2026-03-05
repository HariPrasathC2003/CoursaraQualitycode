package com.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.entity.Lesson;

public interface LessonRepo extends JpaRepository<Lesson, Integer> {
}
