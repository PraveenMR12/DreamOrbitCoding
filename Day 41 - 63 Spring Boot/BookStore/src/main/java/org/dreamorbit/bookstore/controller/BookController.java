package org.dreamorbit.bookstore.controller;

import java.util.List;

import org.dreamorbit.bookstore.payload.ApiResponse;
import org.dreamorbit.bookstore.payload.BookDto;
import org.dreamorbit.bookstore.service.BookService;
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
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/book")
public class BookController {
	
	@Autowired
	private BookService bookService;
	
	@PostMapping("/create")
	public ResponseEntity<BookDto> createBook(@RequestBody BookDto book){
		return new ResponseEntity<BookDto>(bookService.createBook(book), HttpStatus.CREATED);
	}
	@PutMapping("/update")
	public ResponseEntity<BookDto> updateBook(@RequestBody BookDto book){
		return new ResponseEntity<BookDto>(bookService.updateBook(book), HttpStatus.OK);
	}
	@GetMapping("/get/{id}")
	public ResponseEntity<BookDto> getByBookId(@PathVariable("id") int bookId){
		return new ResponseEntity<BookDto>(bookService.getById(bookId), HttpStatus.FOUND);
	}
	@GetMapping("/get/all")
	public ResponseEntity<List<BookDto>> getAllBooks(){
		return new ResponseEntity<List<BookDto>>(bookService.getAllBook(), HttpStatus.FOUND);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ApiResponse> deleteBook(@PathVariable("id") int bookId){
		bookService.deleteBook(bookId);
		return ResponseEntity.ok(new ApiResponse("Book Deleted", true));
	}

}
