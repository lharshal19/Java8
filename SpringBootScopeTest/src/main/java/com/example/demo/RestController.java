package com.example.demo;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.websocket.server.PathParam;

@org.springframework.web.bind.annotation.RestController
//@Scope("request")
public class RestController {

	public RestController() {
		System.out.println("RestController : " + this.hashCode());
	}

	@Autowired
	private Student student;
	//private ObjectProvider<Student> student;
	
//	@Autowired
//	private StudentService studentService;

	@GetMapping("/test")
	public void getMessage() {
		System.out.println("student : " + student.hashCode());
		//System.out.println("student : " + student.getObject().hashCode());
//		System.out.println("StudentService : " + studentService.getStudent().hashCode());
	}

}
