package com.example.demo.controller;

import java.net.http.HttpClient;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Exception.CustomerNotFoundException;
import com.example.demo.Exception.ErrorResponse;
import com.example.demo.dto.CustomerDTO;
import com.example.demo.entity.Customer;
import com.example.demo.service.CustomerService;

import jakarta.servlet.http.HttpServlet;

@RestController
@RequestMapping("/v1/app")
public class AppController {
	
	private final CustomerService customerService;

    public AppController(CustomerService customerService) {
        this.customerService = customerService;
    }
	
	@GetMapping("/{id}")
	@ResponseBody
	public CustomerDTO getCustomer(@PathVariable Long id)
	{
		return customerService.findCustomer(id);
	}
	
	@PutMapping("/update/{id}")
	public CustomerDTO updateCustomer(@PathVariable Long id ,@RequestBody Customer customer) {
		
		return customerService.updateCustomer(id, customer);
		
	}
	
	@GetMapping("/transactional")
	public String getMethod() {
		customerService.methodB();
		return "success";
	}

	//added by suyog today
	public void addition()
	{
		System.out.println("Thi is addition method");
	}

	//added by suyog today 1
	public void subtraction()
	{
		System.out.println("This is substraction method");
	}

	
	public void multiplication(){
		System.out.println("This is multiplication method");
	}


}
