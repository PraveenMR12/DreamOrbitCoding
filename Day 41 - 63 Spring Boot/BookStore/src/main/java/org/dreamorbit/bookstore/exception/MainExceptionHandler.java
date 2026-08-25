package org.dreamorbit.bookstore.exception;

import org.dreamorbit.bookstore.payload.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MainExceptionHandler {

	@ExceptionHandler(value = ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse> userNotFoundExceptionHandler(ResourceNotFoundException ue){
		return new ResponseEntity<ApiResponse>(new ApiResponse(ue.getMessage(), false), HttpStatus.BAD_GATEWAY);
	}
	
	@ExceptionHandler(value = InvalidCredentialsException.class)
	public ResponseEntity<ApiResponse> invalidCredentialsExceptionHandler(InvalidCredentialsException ue){
		return new ResponseEntity<ApiResponse>(new ApiResponse(ue.getMessage(), false), HttpStatus.BAD_GATEWAY);
	}
	
}
