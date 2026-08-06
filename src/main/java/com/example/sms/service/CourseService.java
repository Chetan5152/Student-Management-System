package com.example.sms.service;

import java.util.List;

import com.example.sms.entity.Course;

public interface CourseService {

	Course saveCourse(Course course);
	
	List<Course> getAllCourses();
	
	Course getCourseById(Long id);
	
	void deleteCourse(Long id);
}
