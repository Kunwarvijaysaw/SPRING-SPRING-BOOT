package com.kumar.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kumar.main.entity.Student;
import com.kumar.main.repository.StudentRepository;

@Service
public class StudentService implements I_StudentService {
	
	@Autowired
	StudentRepository studentRepository;

	@Override
	public Student addStudent(Student student) {
		Student save=studentRepository.save(student);
		if(save!=null) {
			System.out.println("Data Inserted Sucessfully...");
		}else {
			System.out.println("Data not inserted ..");
		}
		return save;
	}

	@Override
	public List<Student> allStudent() {
		
		return studentRepository.findAll();
	}

	@Override
	public Student updateStudent(int id, Student student) {
		Student stu =studentRepository.findById((long) id).orElse(null);
		if(stu !=null) {
			stu.setName(student.getName());
			stu.setDept(student.getDept());
			stu.setMarks(student.getMarks());
			return studentRepository.save(stu);
		}
		
		
		return null;
	}

	@Override
	public void deleteStudent(int id) {
		Student student=studentRepository.findById((long) id).orElse(null);
		if(student!=null) {
			studentRepository.delete(student);
			 System.out.println("Student deleted successfully.");
	    } else {
	        System.out.println("Student not found.");
	    }
			
		
	}

	@Override
	public Student findById(int id) {
		
		return studentRepository.findById((long)id).orElse(null);
	}

}
