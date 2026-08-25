package org.dreamorbit.bookstore.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int bookId;
	private String bookName;
	private String author;
	private double price;
	private double rating;
	@ManyToMany(mappedBy = "books")
	private List<Cart> carts;
	@ManyToMany(mappedBy = "books")
	private List<Wishlist> wishlists;
	@ManyToMany(mappedBy = "books")
	private List<User> users;
}
