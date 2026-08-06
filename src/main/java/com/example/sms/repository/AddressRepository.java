package com.example.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sms.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long>{
	
}
