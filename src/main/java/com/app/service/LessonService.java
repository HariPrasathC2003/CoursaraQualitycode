package com.app.service;

import com.app.entity.Lesson;
import com.app.repo.LessonRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LessonService {

    private final LessonRepo lessonRepository;

    public LessonService(LessonRepo lessonRepository) {
        this.lessonRepository = lessonRepository;
    }

    public List<Lesson> getAllLessons() {
        return lessonRepository.findAll();
    }

    public Lesson saveLesson(Lesson lesson) {
        return lessonRepository.save(lesson);
    }
}
