package com.example.sms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import com.example.sms.dto.StudentDTO;
import com.example.sms.entity.Student;
import com.example.sms.service.StudentService;

import java.io.IOException;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Student saveStudent(@Valid @RequestBody Student student) {

        return studentService.saveStudent(student);

    }
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public List<Student> getAllStudents(){
    	return studentService.getAllStudents();
    }
    @GetMapping("/{id}")
    public Student getStudentbyId(@PathVariable Long id) {
    	return studentService.getStudentbyId(id);
    }
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Student updateStudentById(@PathVariable Long id, @Valid @RequestBody Student student) {
    	return studentService. updateStudentById( id,student);
    }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteStudent(@PathVariable Long id) {
    	studentService.deleteStudent(id);
    	
    	return "Record Deleted successfully";
    }
    @GetMapping("/page")
    public Page<StudentDTO> getStudents(
    		
    		@RequestParam (defaultValue = "0") int page,
    		
    		@RequestParam (defaultValue = "5") int size){
    	
    	return studentService.getStudents(page, size);
    }
    @GetMapping("/sort")
    public List<StudentDTO> getStudentSorted(@RequestParam String field){
    	return studentService.getStudentSorted(field);
    }
    @GetMapping("/search")
    public List<StudentDTO> searchByFirstName(@RequestParam String firstName){
    	return studentService.searchByFirstName(firstName);
    }
    @GetMapping("/course")
    public List<StudentDTO> getStudentByCourse(@RequestParam String course){
    	return studentService.getStudentByCourse(course);
    }
    @PutMapping("/{studentId}/courses")
    public Student assignCoursesToStudent(@PathVariable Long studentId, @RequestBody List<Long> courseIds) {
    	
    	return studentService.assignCoursesToStudent(studentId, courseIds);
    }
    @PostMapping(value = "/{id}/upload",
    		      consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
  
    public String uploadPhoto(@PathVariable Long id, @RequestParam ("file") MultipartFile  file)
                   throws IOException {
    	
    	 System.out.println("Upload API called");
    	 
    	studentService.uploadPhoto(id, file);
    	
    	return "Photo uploaded successfully." ;
    }
}