package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;

//@Component
//@Scope("prototype")
public class StudentService {

	@Autowired
	private Student student;

	private StudentService() {
		System.out.println("StudentService : " + this.hashCode());
	}

	public Student getStudent() {
		return student;
	}

}
