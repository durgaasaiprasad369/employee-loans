package com.tejait.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("template")
public class CommunicationController {

	RestTemplate resTemplate=new  RestTemplate();
	
	@GetMapping("getname")
	public String getName() {
String resp=resTemplate.getForObject("http://localhost:8081/restTemplate/getName", String.class);
String name="Teja IT";		
return name.concat(" "+resp);	// Teja IT Your Java Stop!
	}
}
