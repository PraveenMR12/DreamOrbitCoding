package org.dreamorbit.blog.controller;


import java.util.List;

import org.dreamorbit.blog.payloads.ApiResponse;
import org.dreamorbit.blog.payloads.UserDto;
import org.dreamorbit.blog.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/user")
public class UserController {

	@Autowired
	private UserService userService;
	
	
	//Add user
	@PostMapping("/createUser")
	public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto){
		
		return new ResponseEntity<UserDto>(this.userService.createUser(userDto), HttpStatus.CREATED);
	}
	
	
	//Update User
	@PutMapping("/update/{id}")
	public ResponseEntity<UserDto> updateUser(@RequestBody UserDto dto, @PathVariable("id") int userId){
		
		return new ResponseEntity<UserDto>(this.userService.updateUser(dto, userId), HttpStatus.OK);
	}
	
	//get user
	@GetMapping("/{id}")
	public ResponseEntity<UserDto> getUser(@Valid @PathVariable("id") int userId){
		
		return ResponseEntity.ok(this.userService.getUserById(userId));
	}
	
	//getAllUser
	@GetMapping("/")
	public ResponseEntity<List<UserDto>> getAllUser(){
		
		return ResponseEntity.ok(this.userService.getAllUsers());
	}
	
	//delete user
	@DeleteMapping("/deleteUser/{id}")
	public ResponseEntity<ApiResponse> deleteEmployee(@PathVariable("id")int id){
		this.userService.deleteUser(id);
		return new ResponseEntity<ApiResponse>(new ApiResponse("User Deleted Successfully", true), HttpStatus.OK);
	}
	
	
}
