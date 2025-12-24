package com.tcs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tcs.dto.StudentRequestDTO;
import com.tcs.entity.Student;
import com.tcs.repository.StudentRepository;


@Service
public class StudentServiceImpl implements StudentService {
	
	@Autowired
	private StudentRepository studentRepository;


	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public Student addStudent(StudentRequestDTO dto) {
		Student student = new Student();
		student.setStudentName(dto.getName());
		student.setAge(dto.getAge());
		student.setEmail(dto.getEmail());
		student.setPhone(dto.getPhone());
		student.setUserName(dto.getUsername());
		student.setPassword(passwordEncoder.encode(dto.getPassword()));
		student.setRole("STUDENT");
		return studentRepository.save(student);
	}

	@Override
	public Student updateStudent(Long id, StudentRequestDTO dto) {
		Student student = studentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Student not found"));


				student.setStudentName(dto.getName());
				student.setAge(dto.getAge());
				student.setEmail(dto.getEmail());
				student.setPhone(dto.getPhone());
				return studentRepository.save(student);
	}

	@Override
	public void deleteStudent(Long id) {
		studentRepository.deleteById(id);
	}

	@Override
	public Student getStudentByUsername(String username) {
		return studentRepository.findByUserName(username)
				.orElseThrow(() -> new RuntimeException("Student not found"));
	}

}
