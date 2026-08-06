package com.example.sms.service;

import java.util.List;

import com.example.sms.entity.Address;

public interface AddressService {

	Address saveAddress(Address address);
	
	List<Address> getAllAddresses();
	
	Address getAddressById(Long id);
}
