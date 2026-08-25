package org.dreamorbit.bookstore.exception;

public class UserNotFoundException extends RuntimeException {
	private String fieldName;
	private String field;
	
	public UserNotFoundException(String fieldName, String field) {
		super(String.format("User not found of %s: %s", fieldName, field));
	}

}
