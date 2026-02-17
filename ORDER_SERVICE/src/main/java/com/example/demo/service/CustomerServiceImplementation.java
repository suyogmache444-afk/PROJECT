package com.example.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.Exception.CustomerNotFoundException;
import com.example.demo.dto.CustomerDTO;
import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepository;



@Service
public class CustomerServiceImplementation implements CustomerService{

	@Autowired
	private CustomerRepository customerRepository;
	
	@Override
	@Bean
	public CustomerDTO findCustomer(Long id) {
		CustomerDTO customerDto = new CustomerDTO();
		Customer customer= customerRepository.findById(id)
				.orElseThrow(()-> new CustomerNotFoundException("Customer not Fount in database"));
		customerDto.setId(customer.getId());
		customerDto.setName(customer.getName());
		customerDto.setOrders(customer.getOrders());
		
		return customerDto;
	}
	
	@Override
	public CustomerDTO updateCustomer(Long id, Customer customer) {
		CustomerDTO customerDto = new CustomerDTO();
		Customer existingCustomer = customerRepository.findById(id).orElseThrow(
				()->new CustomerNotFoundException("Customer not found"));
		existingCustomer.setName(customer.getName());
		
		Customer updatedCustomer = customerRepository.save(existingCustomer);
		customerDto.setName(updatedCustomer.getName());
		customerDto.setId(updatedCustomer.getId());
		customerDto.setOrders(updatedCustomer.getOrders());
		return customerDto;
	}
	
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public void methodA()
	{
		System.out.println("Transaction start in method A");
	}
	
	@Transactional(propagation = Propagation.REQUIRED)
	//@Transactional(propagation = Propagation.MANDATORY)
	//@Transactional(propagation = Propagation.NESTED)
	public void methodB()
	{
		System.out.println("Transaction start in method B");
		System.out.println("one");
		System.out.println("two");
		methodA();
		System.out.println("three");
	}
	

}
