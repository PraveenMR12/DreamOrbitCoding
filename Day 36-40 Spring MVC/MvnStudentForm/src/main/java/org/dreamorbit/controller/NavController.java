package org.dreamorbit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class NavController {

	
	@RequestMapping(value = "/login")
	public String navToLogin() {
		return "Login";
	}
	
	@RequestMapping("/register")
	public String navToRegister() {
		return "Register";
	}
}
