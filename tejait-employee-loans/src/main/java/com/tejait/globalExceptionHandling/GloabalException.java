package com.tejait.globalExceptionHandling;

import java.util.Date;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GloabalException {

	@ExceptionHandler(UserNotAvaialableException.class)// specific exception
	public ResponseEntity<ErrorDtls> userNotAvaiable(HttpServletRequest request){
		
		ErrorDtls errorDtls=new ErrorDtls(new Date(), 320, "Not Found", "User Id not Available",request.getRequestURI());
		return new ResponseEntity<>(errorDtls, HttpStatus.BAD_REQUEST);
	}
	
	
	@ExceptionHandler(Exception.class)// common exception
	public ResponseEntity<ErrorDtls> dataException(){
	ErrorDtls errorDtls=new ErrorDtls(new Date(), 450, "Invalid Data", null, null);
	return new ResponseEntity<ErrorDtls>(errorDtls, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(DetailsAlreadyExists.class)// common exception
	public ResponseEntity<ErrorDtls> detailsExistsException(){
	ErrorDtls errorDtls=new ErrorDtls(new Date(), 301, "Provided Existed data i.e, Mobile or Mail etc.,", null, null);
	return new ResponseEntity<ErrorDtls>(errorDtls, HttpStatus.BAD_REQUEST);
	}
}
