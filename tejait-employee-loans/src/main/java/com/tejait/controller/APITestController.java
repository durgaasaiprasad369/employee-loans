package com.tejait.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tejait.api.DLServerClient;
import com.tejait.api.PANServerClient;
import com.tejait.dto.DLRequestDto;
import com.tejait.dto.DLResponseDto;
import com.tejait.dto.PanRequestDto;
import com.tejait.dto.PanResponseDto;

@RestController
@RequestMapping("api")
public class APITestController {


	@Autowired
	PANServerClient panClient;
	
	@PostMapping("fetchPanData")
	public ResponseEntity<PanResponseDto> getPanDetails(@RequestHeader HttpHeaders headers,@RequestBody PanRequestDto request) {
		System.out.println(request.getId_number());
		PanResponseDto response=panClient.getPanDetails(request);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@Autowired
	DLServerClient dlClient;
	@PostMapping("dlVerification")
	public ResponseEntity<DLResponseDto> getDLVerificationDetails(@RequestBody DLRequestDto request){
		DLResponseDto response=dlClient.getDLVerifcation(request);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}
