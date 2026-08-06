package com.example.sms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sms.entity.Course;
import com.example.sms.exception.ResourceNotFoundException;
import com.example.sms.repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService{

	@Autowired
	private CourseRepository courseRepository;
	
	@Override
    public Course saveCourse(Course course) {
		return courseRepository.save(course);
	}
	
	@Override
	public List<Course> getAllCourses(){
		return courseRepository.findAll();
	}
	
	@Override
	public Course getCourseById(Long id) {
		return courseRepository.findById(id)
				.orElseThrow(() ->
				     new ResourceNotFoundException("Course Not Found With Id: "+id));
	}
	
	@Override
	public void deleteCourse(Long id) {
		
		Course course = courseRepository.findById(id)
				.orElseThrow(() ->
				      new ResourceNotFoundException("Course not found with id: "+id));
		
		courseRepository.delete(course);
	}
}
