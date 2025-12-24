package com.tcs.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.dto.StudentRequestDTO;
import com.tcs.entity.Student;
import com.tcs.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	@Autowired
	private StudentService service;


	// USER STORY 1: Add Student (ADMIN)
	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Student> addStudent(@RequestBody StudentRequestDTO dto) {
	return new ResponseEntity<>(service.addStudent(dto), HttpStatus.OK);
	}


	// USER STORY 2: Update Student (ADMIN)
	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Student> updateStudent(@PathVariable Long id,
	@RequestBody StudentRequestDTO dto) {
	return ResponseEntity.ok(service.updateStudent(id, dto));
	}


	// USER STORY 3: Delete Student (ADMIN)
	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
	service.deleteStudent(id);
	return ResponseEntity.ok("Student deleted successfully");
	}


	// USER STORY 4: Student views own data
	@GetMapping("/me")
	@PreAuthorize("hasRole('STUDENT')")
	public ResponseEntity<Student> viewMyDetails(Authentication authentication) {
	String username = authentication.getName();
	return ResponseEntity.ok(service.getStudentByUsername(username));
	}
	}


