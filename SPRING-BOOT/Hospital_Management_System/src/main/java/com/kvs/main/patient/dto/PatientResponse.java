package com.kvs.main.patient.dto;

import java.time.LocalDate;

public class PatientResponse {
	

	private Long id;
    private String patientName;
    private String email;
    private String phone;
    private String gender;
    private LocalDate dateOfBirth;
    private String address;

    public PatientResponse() {
    	
    }

	public PatientResponse(Long id, String patientName, String email, String phone, String gender,
			LocalDate dateOfBirth, String address) {
		super();
		this.id = id;
		this.patientName = patientName;
		this.email = email;
		this.phone = phone;
		this.gender = gender;
		this.dateOfBirth = dateOfBirth;
		this.address = address;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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
