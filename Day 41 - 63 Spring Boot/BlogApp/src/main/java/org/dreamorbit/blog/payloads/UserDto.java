package org.dreamorbit.blog.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserDto {
	
	private int id;
	
	@NotEmpty
	@Size(min = 4, message = "Name should be greater than 4 characters")
	private String name;
	
	@Email(message = "Must be proper email")
	private String email;
	
	@NotEmpty
	@Size(min = 5, max = 10, message = "password should be 5 to 10 characters")
	private String password;
	
	@NotEmpty(message = "Should not be empty")
	private String about;

}
