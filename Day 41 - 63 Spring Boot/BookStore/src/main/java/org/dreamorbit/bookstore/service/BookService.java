package org.dreamorbit.bookstore.service;

import java.util.List;

import org.dreamorbit.bookstore.payload.BookDto;

public interface BookService {

	BookDto createBook(BookDto book);

	BookDto updateBook(BookDto book);

	BookDto getById(int bookId);

	List<BookDto> getAllBook();

	void deleteBook(int bookId);

}
