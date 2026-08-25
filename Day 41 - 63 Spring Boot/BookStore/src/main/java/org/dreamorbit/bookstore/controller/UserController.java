package org.dreamorbit.bookstore.controller;

import java.util.List;

import org.dreamorbit.bookstore.entity.Book;
import org.dreamorbit.bookstore.payload.ApiResponse;
import org.dreamorbit.bookstore.payload.BookDto;
import org.dreamorbit.bookstore.payload.RequestObject;
import org.dreamorbit.bookstore.payload.ResetObject;
import org.dreamorbit.bookstore.payload.ResponseObject;
import org.dreamorbit.bookstore.payload.UserDto;
import org.dreamorbit.bookstore.security.JwtHelper;
import org.dreamorbit.bookstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserService usrService;
	@Autowired
	private JwtHelper jwtHelper;
	
	@PostMapping("/auth/signup")
	public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto){
		return new ResponseEntity<UserDto>(usrService.signInUser(userDto), HttpStatus.CREATED);
	}
	@PostMapping("/auth/login")
	public ResponseEntity<ResponseObject> loginUser(@RequestBody RequestObject request){
		return new ResponseEntity<ResponseObject>(usrService.loginUser(request), HttpStatus.ACCEPTED);
	}
	@PutMapping("/home/update/{id}")
	public ResponseEntity<UserDto> updateUser(@RequestBody UserDto userDto, @PathVariable("id") int id, HttpServletRequest request){
		String header = request.getHeader("Authorization");
		String token = header.substring(7);
		String email = jwtHelper.extractUserName(token);
		userDto.setEmail(email);
		return new ResponseEntity<UserDto>(usrService.updateUser(userDto, id), HttpStatus.CREATED);
	}
	@PostMapping("/home/forgotPassword")
	public ResponseEntity<ApiResponse> forgotPassword(@RequestBody RequestObject request){
		usrService.forgotPassword(request.getEmail());
		return new ResponseEntity<ApiResponse>(new ApiResponse("Otp sent Successfully", true), HttpStatus.CREATED);
	}
	@PostMapping("/home/resetPassword")
	public ResponseEntity<ApiResponse> resetPassword(@RequestBody ResetObject reset){
		UserDto dto = usrService.resetPassword(reset);
		return new ResponseEntity<ApiResponse>(new ApiResponse("password reset succefully of "+dto.getFullName(), true), HttpStatus.CREATED);
	}
	@DeleteMapping("/home/delete/{id}")
	public ResponseEntity<ApiResponse> deleteUser( @PathVariable("id") int id, HttpServletRequest request){
		String header = request.getHeader("Authorization");
		String token = header.substring(7);
		String email = jwtHelper.extractUserName(token);
		
		usrService.deleteById(id, email);
		return new ResponseEntity<ApiResponse>(new ApiResponse("Deleted Successfully", true), HttpStatus.CREATED);
	}
	@GetMapping("/home/get/{id}")
	public ResponseEntity<UserDto> findUserById(@PathVariable("id") int id){
		UserDto dto = usrService.findById(id);
		return new ResponseEntity<UserDto>(dto, HttpStatus.CREATED);
	}
	@GetMapping("/home/get")
	public ResponseEntity<List<UserDto>> findAllUser(){
		List<UserDto> dtos = usrService.findAllUser();
		return new ResponseEntity<List<UserDto>>(dtos, HttpStatus.CREATED);
	}
	@GetMapping("/home/books")
	public ResponseEntity<List<BookDto>> findAllBook(HttpServletRequest request){
		String header = request.getHeader("Authorization");
		String token = header.substring(7);
		String email = jwtHelper.extractUserName(token);
		return new ResponseEntity<List<BookDto>>(usrService.getAllBooks(email), HttpStatus.CREATED);
	}
	
	

}
