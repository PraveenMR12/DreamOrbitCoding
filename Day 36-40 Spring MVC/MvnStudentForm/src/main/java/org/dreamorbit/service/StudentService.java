package org.dreamorbit.service;

import java.util.ArrayList;

import org.dreamorbit.entity.Student;
import org.springframework.stereotype.Service;


@Service
public class StudentService {
	
	private ArrayList<Student> list = new ArrayList<>();

	public boolean addStudent(Student student) {
		boolean isPresent = list.stream().anyMatch(e->e.getRollNum().equals(student.getRollNum()));
		if(!isPresent) {
			list.add(student);
		}
		return isPresent;
		
	}

	public Student getStudent(String rollNum, String password) {
		Student student = list.stream()
				.filter(e->e.getRollNum().equals(rollNum) && e.getPassword().equals(password))
				.findFirst().orElse(null);
		
		return student;
		
	}
	
	

}
