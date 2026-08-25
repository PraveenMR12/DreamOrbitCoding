package org.dreamorbit.bookstore.service;

import java.util.List;

import org.dreamorbit.bookstore.payload.BookDto;
import org.springframework.http.HttpStatusCode;

public interface WishlistService {

	BookDto addBookToWishlist(BookDto bookDto, String email);

	List<BookDto> getAllBooksInWishlist(String email);

	List<BookDto> removeBooksInWishlist(BookDto bookDto, String email);

	

}
