package com.abhi.sms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abhi.sms.entity.Student;
import com.abhi.sms.service.StudentService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*")
public class StudentController {

	@Autowired
	private StudentService service;
	
	@PostMapping
	public Student addStudent(@Valid @RequestBody Student student) {
		return service.saveStudent(student);
	}
	
	@GetMapping
	public List<Student> getAllStudents(){
		return service.getAllStudents();
	}
	
	@GetMapping("/{id}")
	public Student getStudentById(@PathVariable int id) {
		return service.getStudentById(id);
	}
	
	@PutMapping("/{id}")
	public Student updateStudent(@PathVariable int id,@Valid @RequestBody Student student) {
		student.setId(id);
		return service.updateStudent(id,student);
	}
	
	@DeleteMapping("/{id}")
	public void deleteStudent(@PathVariable int id) {
		service.deleteStudent(id);
	}
	
	@GetMapping("/search")
	public List<Student> searchStudents(@RequestParam(required = false) String name, @RequestParam(required = false) String course) {
		return service.searchByNameOrCourse(name, course);
	}
	
	
}
