package com.abhi.sms.service;

import com.abhi.sms.entity.Marks;
import com.abhi.sms.entity.Student;
import com.abhi.sms.repository.MarksRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MarksService {

    private final MarksRepository marksRepository;

    public MarksService(MarksRepository marksRepository) {
        this.marksRepository = marksRepository;
    }

    public Marks addMarks(Marks marks) {
        return marksRepository.save(marks);
    }

    public List<Marks> getMarksByStudent(Student student) {
        return marksRepository.findByStudent(student);
    }

    public List<Marks> getAllMarks() {
        return marksRepository.findAll();
    }

    public void deleteMarks(int id) {
        marksRepository.deleteById(id);
    }
}

