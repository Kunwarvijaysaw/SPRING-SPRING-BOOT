package com.kumar.main.service;

import java.util.List;

import com.kumar.main.entity.Student;

public interface I_StudentService {
	
	Student addStudent(Student student);
	
	List<Student> allStudent();
	
	 Student updateStudent(int id, Student student);

	  public void deleteStudent(int id);
	  
	  Student findById(int id);
	
	
	

}
