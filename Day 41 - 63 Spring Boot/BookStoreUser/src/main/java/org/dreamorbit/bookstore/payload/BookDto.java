package org.dreamorbit.bookstore.payload;

import lombok.Data;

@Data
public class BookDto {
	private String bookName;
	private String author;
	private double price;
	private double rating;
}
