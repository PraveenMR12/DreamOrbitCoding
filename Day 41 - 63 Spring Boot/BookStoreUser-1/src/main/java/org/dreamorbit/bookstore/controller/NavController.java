package org.dreamorbit.bookstore.controller;

import java.util.Arrays;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class NavController {

	
	@GetMapping("/user/signup")
	public String signUpPage(HttpServletResponse respo) {
		Cookie cookie = new Cookie("token", null);
		cookie.setMaxAge(0);
		cookie.setPath("/user");
		respo.addCookie(cookie);
		
		return "signuppage";
	}
	
	
	@GetMapping("/user/login")
	public String loginPage(HttpServletResponse respo) {
		Cookie cookie = new Cookie("token", null);
		cookie.setMaxAge(0);
		cookie.setPath("/user");
		respo.addCookie(cookie);
		
		return "loginPage";
	}
	
	@GetMapping("/user/home/update")
	public String updatePage(Model m) {
		return "user/home/updatePage";
	}
	
	@GetMapping("/user/home/get")
	public String findUserPage(Model m) {
		return "user/home/getUser";
	}
	
	@GetMapping("/forgotPassword")
	public String forgotPassword() {
		return "user/forgotPassword";
	}
}
