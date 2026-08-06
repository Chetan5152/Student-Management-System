package com.example.sms.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.sms.dto.StudentDTO;
import com.example.sms.entity.Course;
import com.example.sms.entity.Department;
import com.example.sms.entity.Student;
import com.example.sms.exception.ResourceNotFoundException;
import com.example.sms.repository.CourseRepository;
import com.example.sms.repository.DepartmentRepository;
import com.example.sms.repository.StudentRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;


@Service
public class StudentServiceImpl implements StudentService {

	private static final Logger logger = 
			LoggerFactory.getLogger(StudentServiceImpl.class);
	
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private DepartmentRepository departmentRepository;
    
    
    @Override
    public Student saveStudent(Student student) {
    	
    	if (student.getDepartment() != null) {
    		
    		Long departmentId = student.getDepartment().getId();
    		
    		Department department = departmentRepository.findById(departmentId)
    				.orElseThrow(() ->
    				     new ResourceNotFoundException("Department not found with id: " + departmentId));
    		student.setDepartment(department);
    		
    	}
    	Student savedStudent = studentRepository.save(student);
    	
    	logger.info("Saving student: {}",savedStudent.getFirstName());
    	
        return savedStudent;
    }
    @Override
    public List<Student> getAllStudents(){
    	return studentRepository.findAll();
    }
    @Override
    public Student getStudentbyId(Long id) {
    	return studentRepository.findById(id)
    	        .orElseThrow(() ->
    	                new ResourceNotFoundException("Student not found with id: " + id));
    }
    @Override
    public Student updateStudentById(Long id , Student student) {
    	
    	Student ExistingStudent = studentRepository.findById(id).orElseThrow( () -> 
    	 new ResourceNotFoundException ("Student not found with id : "+id));
    	
    	
    	if(ExistingStudent != null) {
    		ExistingStudent.setFirstName(student.getFirstName());
    		ExistingStudent.setLastName(student.getLastName());
    		ExistingStudent.setEmail(student.getEmail());
    		ExistingStudent.setCourse(student.getCourse());
    		ExistingStudent.setMobile(student.getMobile());
    		
    		return studentRepository.save(ExistingStudent);
    	}
    	return null;
    	
    }
    @Override
    public void deleteStudent(Long id) {
    	Student student = studentRepository.findById(id).orElseThrow(() ->
    	                  new ResourceNotFoundException ("Student not found with id: "+id));
    	studentRepository.delete(student);
    }
    @Override
    public Page<StudentDTO> getStudents(int page, int size){
    	
    	Pageable pageable = PageRequest.of(page, size);
    	
    	Page<Student> students = studentRepository.findAll(pageable);
    	
    	return students.map(this::convertToDTO);
    }
    private StudentDTO convertToDTO(Student student ) {
    	
    	StudentDTO dto = new StudentDTO ();
    	
    	dto.setId(student.getId());
    	dto.setFirstName(student.getFirstName());
    	dto.setLastName(student.getLastName());
    	dto.setEmail(student.getEmail());
    	dto.setCourse(student.getCourse());
    	dto.setMobile(student.getMobile());
    	
    	if(student.getDepartment() != null) {
    		dto.setDepartmentId(student.getDepartment().getId());
    	}
    	
    	return dto;
    } 	
    @Override
    public List<StudentDTO> getStudentSorted(String field){
    	List<Student> students = studentRepository.findAll(Sort.by(field));
    	
        return students.stream()
        		.map(this::convertToDTO)
        		.toList();
        
    }
    @Override
    public List<StudentDTO> searchByFirstName(String firstName){
    	
    	List<Student> students = studentRepository.findByFirstName(firstName);
    	
    	return  students.stream()
        		.map(this::convertToDTO)
        		.toList();
        
    }
    @Override
    public List<StudentDTO> getStudentByCourse(String course){
    	
    	List<Student> students = studentRepository.findStudentByCourse(course);
    	
    	return students.stream()
    			.map(this::convertToDTO)
    			.toList();
    }
    @Override
   public Student assignCoursesToStudent(Long studentId,List<Long> courseIds) {
    	
    	Student student = studentRepository.findById(studentId)
    			.orElseThrow(() ->
    			         new ResourceNotFoundException ("Student not found with id: "+ studentId));
    	
    	List<Course> courses = courseRepository.findAllById(courseIds);
    	
    	student.setCourses(courses);
    	
    	return studentRepository.save(student);
    }
    @Value("${file.upload-dir}")
    private String uploadDir;
    
    @Override
    public void uploadPhoto(Long studentId, MultipartFile file) throws IOException{
    	
    	Student student = studentRepository.findById(studentId)
    			.orElseThrow(() ->
    			          new ResourceNotFoundException("Student not found with id: " + studentId));
    	
    	String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename(); 
    	
    	Path path = Paths.get(uploadDir);
    	
    	if (!Files.exists(path)) {
    		Files.createDirectories(path);
    	}
    	
    	Files.copy(file.getInputStream(),
    			path.resolve(fileName),
    			StandardCopyOption.REPLACE_EXISTING);
    	
    	student.setPhoto(fileName);
    	
    	studentRepository.save(student);
    	
    	logger.info("Phot uploaded successfully for student IO: {}",studentId);
    	}
    
    
}