package org.dreamorbit.bookstore.controller;

import java.util.Arrays;
import java.util.List;


import org.dreamorbit.bookstore.payload.ApiResponse;
import org.dreamorbit.bookstore.payload.RequestObject;
import org.dreamorbit.bookstore.payload.ResetObject;
import org.dreamorbit.bookstore.payload.ResponseObject;
import org.dreamorbit.bookstore.payload.UserDto;
import org.dreamorbit.bookstore.security.JwtHelper;
import org.dreamorbit.bookstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserService usrService;
	@Autowired
	private JwtHelper jwtHelper;
	
	@PostMapping("/signup")
	public String createUser(@ModelAttribute UserDto userDto){
		
		usrService.signInUser(userDto);
		return "loginPage";
	}
	@PostMapping("/login")
	public String loginUser(@ModelAttribute RequestObject request, Model m, HttpSession session,
			 HttpServletResponse res){
		ResponseObject response = usrService.loginUser(request);
		final String token = response.getToken();
		System.out.println("called formlkdjmsd dsjkldf ");
		Cookie cookie = new Cookie("token",token);
		cookie.setMaxAge(Integer.MAX_VALUE);
		res.addCookie(cookie);
		
		return "redirect:/user/home";
	}
	
	@GetMapping("/home")
	public String homePage(Model m, HttpServletRequest request) {
		System.out.println("Home");
		
		String token =null;
		for (Cookie cookie : request.getCookies()) {
			if (cookie.getName().equals("token")) {
				token = cookie.getValue();
			}
		}
		
		UserDto userDto= usrService.findByEmail(jwtHelper.extractUserName(token));
		m.addAttribute("UserName", userDto.getFullName());
		
		return "/user/home/home";
	}
	
	@PostMapping("/home/updateUser")
	public String updateUser(@ModelAttribute UserDto userDto, HttpServletRequest request){
		String token =null;
		for (Cookie cookie : request.getCookies()) {
			if (cookie.getName().equals("token")) {
				token = cookie.getValue();
			}
		}
		userDto.setEmail(jwtHelper.extractUserName(token));
		UserDto dto = usrService.updateUser(userDto);
		
		return "redirect:/user/home";
	}
	@PostMapping("/forgotPassword")
	public String forgotPassword(@RequestParam String email){
		usrService.forgotPassword(email);
		return "user/resetPassword";
	}
	@PostMapping("/resetPassword")
	public String resetPassword(@ModelAttribute ResetObject reset){
		UserDto dto = usrService.resetPassword(reset);
		return "loginPage";
	}
	@GetMapping("/home/deleteUser")
	public String deleteUser(HttpServletRequest req, HttpServletResponse respo){
		String token=null;
		for (Cookie cookie : req.getCookies()) {
			if (cookie.getName().equals("token")) {
				token = cookie.getValue();
			}
		}
		
		usrService.deleteByEmail(this.jwtHelper.extractUserName(token));
		Cookie cookie = new Cookie("token", null);
		cookie.setMaxAge(0);
		cookie.setPath("/user");
		respo.addCookie(cookie);
		return "redirect:/user/login";
	}
	@PostMapping("/home/getUser")
	public String findUserById(@RequestParam String email, Model m){
		UserDto dto = usrService.findByEmail(email);
		m.addAttribute("user", dto);
		return "user/home/getUser";
	}
	@GetMapping("/home/getAll")
	public String  findAllUser(Model m){
		List<UserDto> dtos = usrService.findAllUser();
		m.addAttribute("users", dtos);
		return "user/home/getUser";
	}
	@GetMapping("/home/logoutUser")
	public String  logoutUser(HttpServletRequest req, HttpServletResponse respo){
		Cookie cookie = new Cookie("token", null);
		cookie.setMaxAge(0);
		cookie.setPath("/user");
		respo.addCookie(cookie);
		
		return "redirect:/user/login";
	}

}
