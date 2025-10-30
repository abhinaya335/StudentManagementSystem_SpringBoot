package com.abhi.sms.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhi.sms.entity.Attendance;
import com.abhi.sms.entity.Student;

public interface AttendanceRepository extends JpaRepository<Attendance, Integer> {

	List<Attendance> findByStudent(Student student);
	List<Attendance> findByDate(LocalDate date);
}
