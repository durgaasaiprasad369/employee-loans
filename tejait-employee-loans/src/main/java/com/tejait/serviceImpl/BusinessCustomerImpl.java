package com.tejait.serviceImpl;

import org.springframework.stereotype.Service;

import com.tejait.service.CustomerService;

//@Service("business")
@Service
public class BusinessCustomerImpl implements CustomerService{

	@Override
	public String getCustomerType() {	
		return "Business Customer";
	}

}
