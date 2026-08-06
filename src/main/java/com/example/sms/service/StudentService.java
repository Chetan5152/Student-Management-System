package com.example.sms.service;

import com.example.sms.dto.StudentDTO;
import com.example.sms.entity.Student;

import java.io.IOException;
import java.util.List;
 import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

public interface StudentService {

    Student saveStudent(Student student);
    
    List<Student> getAllStudents();

	Student getStudentbyId(Long id);
	
	Student updateStudentById(Long id, Student student); 
	
	void deleteStudent(Long id);
	
	Page<StudentDTO> getStudents(int page, int size);
	
	List<StudentDTO> getStudentSorted(String field);
	
	List<StudentDTO> searchByFirstName(String firstName);
	
	List<StudentDTO> getStudentByCourse(String course);
	
	Student assignCoursesToStudent(Long studentId,List<Long> courseIds);

	void uploadPhoto(Long studentId, MultipartFile file) throws IOException;
}