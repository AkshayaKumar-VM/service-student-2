package com.tcs.dto;

public class StudentResponseDTO {
	
	private Long studentId;
	private String name;
	private int age;
	private String email;
	private String phone;
	
	public StudentResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public StudentResponseDTO(Long studentId, String name, int age, String email, String phone) {
		super();
		this.studentId = studentId;
		this.name = name;
		this.age = age;
		this.email = email;
		this.phone = phone;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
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
	
	

	
}
