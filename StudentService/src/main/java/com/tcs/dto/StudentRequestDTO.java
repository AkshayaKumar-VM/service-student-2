package com.tcs.dto;

public class StudentRequestDTO {
	
	private String name;
	private int age;
	private String email;
	private String phone;
	private String username;
	private String password;
	
	public StudentRequestDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public StudentRequestDTO(String name, int age, String email, String phone, String username, String password) {
		super();
		this.name = name;
		this.age = age;
		this.email = email;
		this.phone = phone;
		this.username = username;
		this.password = password;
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

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	
	

}
