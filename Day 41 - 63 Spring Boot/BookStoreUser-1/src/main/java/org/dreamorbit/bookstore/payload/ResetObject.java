package org.dreamorbit.bookstore.payload;

import lombok.Data;

@Data
public class ResetObject {

	private String otp;
	private String newPassword;
}
