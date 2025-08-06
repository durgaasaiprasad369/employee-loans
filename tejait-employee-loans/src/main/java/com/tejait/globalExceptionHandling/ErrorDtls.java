package com.tejait.globalExceptionHandling;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class ErrorDtls {

	Date timestamp;
	Integer status;
	String error;
	String message;
	String path;
	
	
}
