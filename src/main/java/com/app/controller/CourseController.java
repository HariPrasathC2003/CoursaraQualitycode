package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.entity.Course;
import com.app.service.CourseService;
@CrossOrigin("http://localhost:5173/")
@RestController
@RequestMapping("/api/course")

public class CourseController {

	@Autowired
	private CourseService courseservice;

	@PostMapping
	public String courseadd(@RequestBody Course u) {
		return courseservice.addCourse(u);
	}

	@GetMapping
	public List<Course> getdata(){
		return courseservice.getAlluser();
	}
	
	@DeleteMapping
	public String deleteuser(@RequestParam int id) {
		return courseservice.deleteCourse(id);
		
	}

}
