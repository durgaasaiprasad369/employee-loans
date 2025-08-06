package com.tejait.globalExceptionHandling;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
public class DetailsAlreadyExists extends RuntimeException{

	public DetailsAlreadyExists(String string) {
		// TODO Auto-generated constructor stub
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
