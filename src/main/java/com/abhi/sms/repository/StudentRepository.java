package com.abhi.sms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhi.sms.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

	List<Student> findByNameContainingIgnoreCase(String name);
	List<Student> findByCourse(String course);
}
