package com.abhi.sms.repository;

import com.abhi.sms.entity.Marks;
import com.abhi.sms.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MarksRepository extends JpaRepository<Marks, Integer> {
    List<Marks> findByStudent(Student student);
}

