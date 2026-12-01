package com.kvs.main.patient.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;


public class PatientRequest {
	 @NotBlank(message = "Patient name is required")
	    private String patientName;

	    @NotBlank(message = "Email is required")
	    @Email(message = "Enter a valid email")
	    private String email;

	    @NotBlank(message = "Phone is required")
	    @Pattern(regexp = "^[0-9]{10,15}$",
	             message = "Phone must contain 10 to 15 digits")
	    private String phone;

	    private String gender;

	    @Past(message = "Date of birth must be in the past")
	    private LocalDate dateOfBirth;

	    private String address;

	    public PatientRequest() {
	    }

	    public String getPatientName() {
	        return patientName;
	    }

	    public void setPatientName(String patientName) {
	        this.patientName = patientName;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getPhone() {
	        return phone;
	    }

	    public void setPhone(String phone) {
	        this.phone = phone;
	    }

	    public String getGender() {
	        return gender;
	    }

	    public void setGender(String gender) {
	        this.gender = gender;
	    }

	    public LocalDate getDateOfBirth() {
	        return dateOfBirth;
	    }

	    public void setDateOfBirth(LocalDate dateOfBirth) {
	        this.dateOfBirth = dateOfBirth;
	    }

	    public String getAddress() {
	        return address;
	    }

	    public void setAddress(String address) {
	        this.address = address;
	    }
	}