package com.example.demo;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Student {

	private static volatile Student st;
	private static volatile boolean flag=false;

	/*private Student() throws Exception{
		System.out.println("Student constructor");
		
		if(flag == true)
			throw new Exception();
		flag=true;
		//if(f)
	}*/

	public static Student getInstance() throws Exception {
		if (st == null) {
			synchronized (Student.class) {
				if (st == null) {
					st = new Student();
				}
			}
		}
		return st;
	}
}
