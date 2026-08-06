package com.example.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sms.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department,Long>{

}
