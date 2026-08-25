package org.dreamorbit.controller;

import org.dreamorbit.entity.Student;
import org.dreamorbit.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentController {
	
	@Autowired
	private StudentService service;
	
	@RequestMapping(value = "/registered", method = RequestMethod.POST)
	public String Register(@ModelAttribute Student student, Model model) {
		boolean isPresent = service.addStudent(student);
		if(!isPresent) {
			return "Home";
		}
		return "Register";
	}
	
	@RequestMapping(value = "/loging", method = RequestMethod.POST)
	public String Login(@RequestParam("rollNum") String rollNum, @RequestParam("password") String password, Model model) {
		Student student = service.getStudent(rollNum, password);
		if(student!=null) {
			model.addAttribute("student", student);
			return "Home";
		}
		
		
		return "Login";
	}

}
