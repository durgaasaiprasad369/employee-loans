package com.tejait.controller;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tejait.model.PersonDetails;
import com.tejait.service.PersonService;


@RestController
@RequestMapping("person")
public class PersonController {

	@Autowired
	PersonService service;
	
	@PostMapping("readJson")
	public ResponseEntity<List<PersonDetails>> readPersonData(@RequestParam("file") MultipartFile file){
		List<PersonDetails> savedList=null;
		ObjectMapper mapper = new ObjectMapper();
		TypeReference<List<PersonDetails>> typeReference = new TypeReference<List<PersonDetails>>(){};	
	//	InputStream inputStream = TypeReference.class.getResourceAsStream("/personaldetails.json");
		List<PersonDetails> personsList=null;
		try {
			 personsList = mapper.readValue(file.getBytes(),typeReference);
			personsList.stream().forEach(System.out::println);
			//savedList=service.savePersonDetails(personsList);
			System.out.println("Person Details Saved!");
		} catch (IOException e){
			System.out.println("Unable to save person Deatils: " + e.getMessage());
		}
		return new ResponseEntity<>(personsList, HttpStatus.OK);
		
	}
}
