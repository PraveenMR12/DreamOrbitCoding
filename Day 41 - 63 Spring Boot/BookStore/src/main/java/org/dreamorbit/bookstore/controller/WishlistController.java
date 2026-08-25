package org.dreamorbit.bookstore.controller;

import java.util.List;

import org.dreamorbit.bookstore.payload.BookDto;
import org.dreamorbit.bookstore.security.JwtHelper;
import org.dreamorbit.bookstore.service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/user/wishlist")
public class WishlistController {

	@Autowired
	private WishlistService wishlistService;
	@Autowired
	private JwtHelper jwtHelper;
	
	@PostMapping("/addBook")
	public ResponseEntity<BookDto> addBookToWishlist(@RequestBody BookDto bookDto, HttpServletRequest request){
		String header = request.getHeader("Authorization");
		String token = header.substring(7);
		String email = jwtHelper.extractUserName(token);
		return new ResponseEntity<BookDto>(wishlistService.addBookToWishlist(bookDto, email), HttpStatus.ACCEPTED);
		
	}
	
	@GetMapping("/getAllBooks")
	public ResponseEntity<List<BookDto>> getAllBooksInWishlist(HttpServletRequest request){
		String header = request.getHeader("Authorization");
		String token = header.substring(7);
		String email = jwtHelper.extractUserName(token);
		return new ResponseEntity<List<BookDto>>(wishlistService.getAllBooksInWishlist(email),  HttpStatus.FOUND);
		
	}
	
	@DeleteMapping("/removeBook")
	public ResponseEntity<List<BookDto>> removeBooksInWishlist(@RequestBody BookDto bookDto, HttpServletRequest request){
		String header = request.getHeader("Authorization");
		String token = header.substring(7);
		String email = jwtHelper.extractUserName(token);
		return new ResponseEntity<List<BookDto>>(wishlistService.removeBooksInWishlist(bookDto, email),  HttpStatus.OK);
		
	}
	
}
