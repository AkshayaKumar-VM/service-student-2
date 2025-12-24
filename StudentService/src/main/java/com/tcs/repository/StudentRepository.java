package com.tcs.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

	Optional<Student> findByUserName(String username);
}
