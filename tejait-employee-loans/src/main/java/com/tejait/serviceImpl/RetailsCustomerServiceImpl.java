package com.tejait.serviceImpl;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.tejait.service.CustomerService;

//@Service("retail")
@Primary
@Service
public class RetailsCustomerServiceImpl implements CustomerService{

	@Override
	public String getCustomerType() {	
		return "Retailer Customer";
	}
}
