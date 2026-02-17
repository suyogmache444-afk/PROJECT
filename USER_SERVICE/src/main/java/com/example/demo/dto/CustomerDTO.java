package com.example.demo.dto;

import java.util.List;
import com.example.demo.entity.Order;

public class CustomerDTO {

	private Long id;
    private String name;
	private List<Order> orders;
	
	
	
	public CustomerDTO() {
		super();
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Order> getOrders() {
		return orders;
	}
	public void setOrders(List<Order> orders) {
		this.orders = orders;
	}
	
	
}
