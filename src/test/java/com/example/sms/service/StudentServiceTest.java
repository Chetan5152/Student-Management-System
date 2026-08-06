package com.example.sms.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.sms.entity.Student;
import com.example.sms.exception.ResourceNotFoundException;
import com.example.sms.repository.StudentRepository;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

	@Mock
	private StudentRepository studentRepository;
	
	@InjectMocks
	private StudentServiceImpl studentService;
	
	@Test
	void testSaveStudent() {
		
		Student student = new Student();
		
		student.setFirstName("chetan");
		student.setLastName("choudhari");
		
		when(studentRepository.save(student)).thenReturn(student);
		
		Student saveStudent = studentService.saveStudent(student);
		
		assertEquals("chetan",saveStudent.getFirstName());
	}
	
	@Test
	void testGetStudentById() {
		
		Student student = new Student();
		student.setId(1L);
		student.setFirstName("chetan");
		
		when(studentRepository.findById(1L))
		.thenReturn(Optional.of(student));
		
		Student foundStudent = studentService.getStudentbyId(1L);
		
		assertEquals("chetan",foundStudent.getFirstName());
		
		verify(studentRepository,times(1)).findById(1l);
	}
	
	@Test
	void testGetStudentById_NotFound() {
		
		when(studentRepository.findById(1L))
		.thenReturn(Optional.empty());
		
		ResourceNotFoundException exception = 
				assertThrows (ResourceNotFoundException.class, () -> {
					studentService.getStudentbyId(1L);
				});
		
		assertEquals("Student not found with id: 1",
				exception.getMessage());
	}
	
	@Test
	void testGetAllStudents() {
		
		Student student1 = new Student();
		student1.setId(1L);
		student1.setFirstName("chetan");
		
		Student student2 = new Student();
		student2.setId(2L);
		student2.setFirstName("Rahul");
		
		List<Student> students = List.of(student1, student2);
		
		when(studentRepository.findAll()).thenReturn(students);
		
		List<Student> result = studentService.getAllStudents();
		
		assertEquals(2,result.size());
		assertEquals("chetan",result.get(0).getFirstName());
		
		verify(studentRepository,times(1)).findAll();
	}
	
	@Test
	void testDeleteStudent() {
		
		
		Student student = new Student();
		student.setId(1L);
		student.setFirstName("chetan");
		
		when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
		studentService.deleteStudent(1L);
		
		verify(studentRepository,times(1)).findById(1L);
		verify(studentRepository,times(1)).delete(student);
	}
	
	@Test
	void testDeleteStudent_NotFound() {

	    when(studentRepository.findById(1L))
	            .thenReturn(Optional.empty());

	    ResourceNotFoundException exception =
	            assertThrows(ResourceNotFoundException.class,
	                    () -> studentService.deleteStudent(1L));

	    assertEquals("Student not found with id: 1",
	            exception.getMessage());

	    verify(studentRepository, times(1)).findById(1L);
	    verify(studentRepository, never()).delete(any(Student.class));
	}
}
