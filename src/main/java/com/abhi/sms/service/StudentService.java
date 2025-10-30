package com.abhi.sms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abhi.sms.entity.Student;
import com.abhi.sms.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository repository;
	
	public Student saveStudent(Student student) {
		return repository.save(student);
	}
	
	public List<Student> getAllStudents(){
		return repository.findAll();
	}
	
	public Student getStudentById(int id) {
		return repository.findById(id).orElse(null);
	}
	
	public Student updateStudent(int id,Student student) {
		Student s = repository.findById(id).orElse(null);
        if (s != null) {
            s.setName(student.getName());
            s.setAge(student.getAge());
            s.setGender(student.getGender());
            s.setCourse(student.getCourse());
            s.setMobile(student.getMobile());
            s.setAddress(student.getAddress());
            return repository.save(s);
        }
        return null;
	}
	
	public void deleteStudent(int id) {
		repository.deleteById(id);
	}
	
	public List<Student> searchByNameOrCourse(String name,String course){
		if(name!=null && !name.isEmpty())
			return repository.findByNameContainingIgnoreCase(name);
		else if(course!=null && !course.isEmpty())
			return repository.findByCourse(course);
		else
			return repository.findAll();
	}
}
