package com.tcs.service;

import com.tcs.dto.StudentRequestDTO;
import com.tcs.entity.Student;

public interface StudentService {
	
	Student addStudent(StudentRequestDTO dto);
	Student updateStudent(Long id, StudentRequestDTO dto);
	void deleteStudent(Long id);
	Student getStudentByUsername(String username);

}
