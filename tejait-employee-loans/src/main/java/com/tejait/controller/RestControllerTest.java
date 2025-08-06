package com.tejait.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.tejait.model.Employee;

//@RestController
@Controller
@RequestMapping("controllerTest")
public class RestControllerTest {

	@GetMapping("empData")
	@ResponseBody
	public Employee getEmployeeData() {
		Employee e1=new Employee(101, "AB", "Z", "AB Z", "Java", 24, 20000L, "jaabcd12");
		return e1;
	}
}
