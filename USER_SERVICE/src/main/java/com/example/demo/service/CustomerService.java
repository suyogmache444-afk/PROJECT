package com.example.demo.service;

import com.example.demo.dto.CustomerDTO;
import com.example.demo.entity.Customer;

public interface CustomerService {
	
	CustomerDTO findCustomer(Long id);
	CustomerDTO updateCustomer(Long id, Customer customer);
	void methodA();
	void methodB();

}
