package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.entity.Course;
import com.app.repo.CourseRepo;

@Service
public class CourseService {
	@Autowired
	private CourseRepo courserepo;

	public String addCourse(Course u) {

		courserepo.save(u);
		return "Data saved";

	}
	
	
	
	

	public List<Course> getAlluser() {
		return courserepo.findAll();
	}

	public String deleteCourse(int id) {
		Course u = courserepo.findById(id).orElse(null);
		courserepo.delete(u);
		return "User deleted....";
	}



}
