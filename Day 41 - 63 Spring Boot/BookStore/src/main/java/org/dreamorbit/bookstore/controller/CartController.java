package org.dreamorbit.bookstore.controller;

import java.util.List;

import org.dreamorbit.bookstore.payload.BookDto;
import org.dreamorbit.bookstore.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/user/cart")
public class CartController {

	@Autowired
	private CartService cartService;
	
	
	@PostMapping("/addBook")
	public ResponseEntity<List<BookDto>> addCart(@RequestBody BookDto book, HttpServletRequest request){
		String requestHeader =  request.getHeader("Authorization");
		String jwtToken = requestHeader.substring(7);
		
		return new ResponseEntity<List<BookDto>>(cartService.addBooksToCart(book, jwtToken), HttpStatus.CREATED);
	}
	
	@GetMapping("/get/all")
	public ResponseEntity<List<BookDto>> showCart(HttpServletRequest request){
		String requestHeader =  request.getHeader("Authorization");
		String jwtToken = requestHeader.substring(7);
		return new ResponseEntity<List<BookDto>>(cartService.getAllBooks(jwtToken), HttpStatus.FOUND);
	}
	
	@DeleteMapping("/remove")
	public ResponseEntity<List<BookDto>> removeFromCart(@RequestBody BookDto bookDto, HttpServletRequest request){
		String requestHeader =  request.getHeader("Authorization");
		String jwtToken = requestHeader.substring(7);
		return new ResponseEntity<List<BookDto>>(cartService.removeFromCart(jwtToken,bookDto), HttpStatus.FOUND);
	}
	@GetMapping("/purchase")
	public ResponseEntity<List<BookDto>> purchaseBook(HttpServletRequest request){
		String requestHeader =  request.getHeader("Authorization");
		String jwtToken = requestHeader.substring(7); 
		return new ResponseEntity<List<BookDto>>(cartService.addToUser(jwtToken), HttpStatus.ACCEPTED);
	} 
	
}
