package com.crud.jparepository.exception;


public class EmployNotFoundException extends RuntimeException{
	public EmployNotFoundException(String message) {
		super(message);
	}
}
