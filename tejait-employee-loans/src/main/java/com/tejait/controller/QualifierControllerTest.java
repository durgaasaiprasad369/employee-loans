package com.tejait.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tejait.service.CustomerService;

@RestController
@RequestMapping("qualifier")
public class QualifierControllerTest {

	@Autowired
	//@Qualifier("business")
	CustomerService service;
	
	@GetMapping("customer")
	public String getCustomer() {
		String customer=service.getCustomerType();
		return customer;
	}
}
