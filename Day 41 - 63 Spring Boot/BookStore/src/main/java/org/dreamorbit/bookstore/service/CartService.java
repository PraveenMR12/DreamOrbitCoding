package org.dreamorbit.bookstore.service;

import java.util.List;

import org.dreamorbit.bookstore.payload.BookDto;

public interface CartService {

	List<BookDto> getAllBooks(String jwtToken);

	List<BookDto> addBooksToCart(BookDto book, String jwtToken);

	List<BookDto> addToUser(String jwtToken);

	List<BookDto> removeFromCart(String jwtToken, BookDto bookDto);

}
