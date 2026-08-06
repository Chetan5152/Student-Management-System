package com.example.sms.service;

import java.util.List;

import com.example.sms.entity.Department;

public interface DepartmentService {

	Department saveDepartment(Department department);
	
	List<Department> getAlldepartments();
	
	Department getDepartmentById(Long id);
}
