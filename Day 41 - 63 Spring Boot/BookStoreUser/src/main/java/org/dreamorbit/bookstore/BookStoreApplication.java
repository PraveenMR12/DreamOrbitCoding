package org.dreamorbit.bookstore;

import java.util.Date;

import org.dreamorbit.bookstore.entity.Role;
import org.dreamorbit.bookstore.entity.User;
import org.dreamorbit.bookstore.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class BookStoreApplication {
	
	@Autowired
	UserRepository userRepo;

	public static void main(String[] args) {
		SpringApplication.run(BookStoreApplication.class, args);
	}
	
	public void run(String...args) {
		User adminAccount  = userRepo.findByRole(Role.ADMIN);
		if(null== adminAccount) {
			User user = new User();
			user.setEmail("admin@gmail.com");
			user.setFullName("admin");
			user.setPassword(new BCryptPasswordEncoder().encode("admin"));
			user.setRole(Role.ADMIN);
			user.setPhoneNumber(85556654766L);
			user.setCreatedDate(new Date());
			user.setModifiedDate(new Date());
			
			userRepo.save(user);
		}
	}
	
	
}
