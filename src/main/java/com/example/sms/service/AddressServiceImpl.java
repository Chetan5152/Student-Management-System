package com.example.sms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sms.entity.Address;
import com.example.sms.exception.ResourceNotFoundException;
import com.example.sms.repository.AddressRepository;

@Service
public class AddressServiceImpl implements AddressService {

	@Autowired
	private AddressRepository addressRepository;
	
	@Override
	public Address saveAddress(Address address) {
		return addressRepository.save(address);
	}
	
	@Override
	public List<Address> getAllAddresses(){
		return addressRepository.findAll();
	}
	
	@Override
	public Address getAddressById(Long id) {
		return addressRepository.findById(id)
				.orElseThrow(() ->
				     new ResourceNotFoundException("address not found with id: "+ id));
	}
}
