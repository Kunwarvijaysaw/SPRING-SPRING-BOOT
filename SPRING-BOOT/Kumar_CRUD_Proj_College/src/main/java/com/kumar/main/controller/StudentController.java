package com.kumar.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kumar.main.entity.Student;
import com.kumar.main.service.I_StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	@Autowired
	I_StudentService iService;
	
	 @PostMapping("/add")
	    public Student addStudent(@RequestBody Student student) {

	        System.out.println("Name  : " + student.getName());
	        System.out.println("Dept  : " + student.getDept());
	        System.out.println("Marks : " + student.getMarks());

	        return iService.addStudent(student);
	    }
	 @GetMapping("/view")
	 public List<Student> allStudent() {
		return iService.allStudent();
		 
	 }
	 
	 @PutMapping("/update/{id}")
	 public Student updateStudent(@PathVariable int id,@RequestBody Student student) {
		return iService.updateStudent(id, student);
		 
	 }
	 
	 @DeleteMapping("/delete/{id}")
	 public String deleteStudent(@PathVariable int id) {
		 iService.deleteStudent(id);
		 return "Data delete sucessfully................!";
		 
		 
	 }
	 
	 @GetMapping("/viewById/{id}")
	 public Student findById(@PathVariable int id) {
		 return iService.findById(id);
		 
	 }
	
	

}
