package com.kumar.main.entity;

import jakarta.persistence.Table;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="COLLEGE_STUDENT")
public class Student {
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer rollNo;
	String name;
	String dept;
	Double marks;

}
