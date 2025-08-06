package com.tejait.dtoDesignPattern;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("personCard")
public class PersonDtlsController {

	@Autowired
	PersonDtlsService service;
	
	@PostMapping("save")
	public ResponseEntity<PersonDtls> savePersonDtls(@RequestBody PersonDtls personDtls){
		PersonDtls dtls=service.savePersonDtls(personDtls);
		return new ResponseEntity<>(dtls, HttpStatus.OK);
	}
	
	@GetMapping("getAllData")
	public ResponseEntity<List<PersonCardDtlsDTO>> getpersonCardDtls(){
		List<PersonCardDtlsDTO> listOfDto=service.findAllData();
		return new ResponseEntity<>(listOfDto, HttpStatus.OK);
	}
}
