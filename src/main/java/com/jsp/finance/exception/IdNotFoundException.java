package com.jsp.finance.exception;

public class IdNotFoundException extends RuntimeException{
	
	private String message="Id Not Found";
	
	public IdNotFoundException() {
		
	}
	
	public IdNotFoundException(String message) {
		this.message=message;
	}
	
	@Override
	public String getMessage() {
		return message;
	}

}
