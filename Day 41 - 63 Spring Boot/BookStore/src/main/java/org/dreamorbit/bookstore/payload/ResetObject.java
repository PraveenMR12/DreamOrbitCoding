package org.dreamorbit.bookstore.payload;

import lombok.Data;

@Data
public class ResetObject {

	private int otp;
	private String newPassword;
	private String email;
}
