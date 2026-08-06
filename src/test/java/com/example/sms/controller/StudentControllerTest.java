package com.example.sms.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.sms.entity.Student;
import com.example.sms.security.CustomUserDetailsService;
import com.example.sms.security.JwtAuthenticationFilter;
import com.example.sms.security.JwtService;
import com.example.sms.service.StudentService;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;


import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StudentController.class)
public class StudentControllerTest {

	@Autowired
	private MockMvc mockMvc;
	
	@MockitoBean
	private StudentService studentService;
	
	@MockitoBean
	private JwtService jwtService;
	
	@MockitoBean
	private JwtAuthenticationFilter jwtAuthenticationFilter;
	
	@MockitoBean
	private CustomUserDetailsService customUserDetailsService;
	
	
	@Test
	@WithMockUser(roles = "ADMIN")
	void testGetAllStudents() throws Exception {
		
		Student student = new Student (); 
		student.setId(1L);
		student.setFirstName("chetan");
		student.setLastName("choudhari");
		
		when(studentService.getAllStudents())
		.thenReturn(List.of(student));
		
		mockMvc.perform(get("/students"))
		.andDo(print())
		.andExpect(status().isOk());
		
	}
	
	private final ObjectMapper objectMapper = new ObjectMapper();
	
	@Test
	@WithMockUser(roles = "ADMIN")
	void testSaveStudent() throws Exception {
		
		Student student = new Student();

		student.setId(1L);
		student.setFirstName("chetan");
		student.setLastName("choudhari");
		student.setEmail("chetan@gmail.com");
		student.setCourse("Java");
		student.setMobile("9876543210");
		
		when(studentService.saveStudent(any(Student.class)))
		.thenReturn(student);
		
		mockMvc.perform(post("/students")
		.contentType(MediaType.APPLICATION_JSON)
		.content(objectMapper.writeValueAsString(student)))
		.andDo(print())
		.andExpect(status().isOk());
	}
	
	@Test
	@WithMockUser(roles = "ADMIN")
	void testGetStudentById() throws Exception {

	    Student student = new Student();
	    student.setId(1L);
	    student.setFirstName("Chetan");
	    student.setLastName("Choudhari");
	    student.setEmail("chetan@gmail.com");
	    student.setCourse("Java");
	    student.setMobile("9876543210");

	    when(studentService.getStudentbyId(1L))
	            .thenReturn(student);

	    mockMvc.perform(get("/students/1"))
	    .andDo(print())
	            .andExpect(status().isOk());
	           
	}
}
