package org.dreamorbit.bookstore.exception;

public class UserNotFoundException extends RuntimeException {
	private String entity;
	private String fieldName;
	private String field;
	private String message;
	
	public UserNotFoundException(String fieldName, String field) {
		super(String.format("User not found of %s: %s", fieldName, field));
	}

	public UserNotFoundException(String entity, String fieldName, String field, String message) {
		super(String.format("",""));
		this.fieldName = fieldName;
		this.field = field;
		this.message = message;
		this.entity = entity;
	}

}
