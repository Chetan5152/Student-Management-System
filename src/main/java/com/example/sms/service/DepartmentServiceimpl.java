package com.example.sms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sms.entity.Department;
import com.example.sms.exception.ResourceNotFoundException;
import com.example.sms.repository.DepartmentRepository;

@Service
public class DepartmentServiceimpl implements DepartmentService{

	@Autowired
	private DepartmentRepository departmentRepository;
	
	@Override
	public Department saveDepartment(Department department) {
		return departmentRepository.save(department);
	}
	@Override
	public List<Department> getAlldepartments(){
		return departmentRepository.findAll();
	}
	@Override
	public Department getDepartmentById(Long id) {
		return departmentRepository.findById(id)
				.orElseThrow(() ->
				new ResourceNotFoundException("Department not found with id: "+id));
	}
}
