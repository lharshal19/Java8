package collectMethods.groupBy4.reducing;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

import streamMethods.Student;

public class Example2 {
	
	public static void main(String[] args) {
		


		List<Student> list = Student.getListOfStudents();

		Optional<Student> output = list.stream() // Stream<Student>
				.collect(Collectors.reducing((a, b) -> a.getAge() > b.getAge() ? a : b));
		
		System.out.println(output. get().getAge());
		
		Optional<Student> max = list.stream().max(Comparator.comparing(Student::getAge));
		System.out.println(max.get());
	}

	public static List<Student> getListOfStudents() {
		List<Student> list = new ArrayList<Student>();
		list.add(new Student("Test1", 40));
		list.add(new Student("Test5", 50));
		list.add(new Student("Test3", 30));
		list.add(new Student("Test2", 20));
		list.add(new Student("Test4", 10));
		list.add(new Student("Test4", 10));
		list.add(new Student("Test4", 10));
		return list;
	}

}
