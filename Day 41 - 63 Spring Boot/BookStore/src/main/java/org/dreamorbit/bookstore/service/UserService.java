package org.dreamorbit.bookstore.service;

import java.util.List;

import org.dreamorbit.bookstore.payload.BookDto;
import org.dreamorbit.bookstore.payload.RequestObject;
import org.dreamorbit.bookstore.payload.ResetObject;
import org.dreamorbit.bookstore.payload.ResponseObject;
import org.dreamorbit.bookstore.payload.UserDto;
import org.springframework.security.core.userdetails.UserDetailsService;


public interface UserService {

	UserDto signInUser(UserDto userdto);
	
	ResponseObject loginUser(RequestObject req);
	
	UserDto updateUser(UserDto userDto, int id);
	
	void forgotPassword(String email);
	
	UserDto resetPassword(ResetObject reset);
	
	UserDto findById(int id);
	
	void deleteById(int id, String email);

	List<UserDto> findAllUser();

	List<BookDto> getAllBooks(String email);

	
}
