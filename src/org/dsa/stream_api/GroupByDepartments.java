package org.dsa.stream_api;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Student {
	int id;
	String name;
	String dept;

	public Student(int id, String name, String dept) {
		this.id = id;
		this.name = name;
		this.dept = dept;
	}

	@Override
	public String toString() {
		return "["+ id + ", " + name + ", " + dept + "]";
	}

}

public class GroupByDepartments {
	public static void main(String[] args) {
		List<Student> stds = new ArrayList<Student>();
		stds.add(new Student(101, "rajath", "MECH"));
		stds.add(new Student(102, "yuvaraj", "CS"));
		stds.add(new Student(103, "karthik", "IT"));
		stds.add(new Student(104, "rizwan", "IT"));
		stds.add(new Student(105, "Nacy", "CS"));
		
	      Map<String, List<Student>> collect = stds.stream().collect(Collectors.groupingBy(s-> s.dept));
               System.out.println(collect);
               
                Map<String, List<String>> collect2 = stds.stream().collect(Collectors.groupingBy(s->s.dept , Collectors.mapping(s->s.name, Collectors.toList())));
                   System.out.println(collect2);
                
	}

}
