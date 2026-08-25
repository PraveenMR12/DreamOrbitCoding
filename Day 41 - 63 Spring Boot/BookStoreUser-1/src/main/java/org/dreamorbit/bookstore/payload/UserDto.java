package org.dreamorbit.bookstore.payload;

import lombok.Data;


@Data
public class UserDto {
		private String fullName;
		private String email;
		private String password;
		private long phoneNumber;
		
}
