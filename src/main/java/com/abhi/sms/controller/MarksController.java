package com.abhi.sms.controller;

import com.abhi.sms.entity.Marks;
import com.abhi.sms.entity.Student;
import com.abhi.sms.service.MarksService;
import com.abhi.sms.service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/marks")
@CrossOrigin(origins = "*")
public class MarksController {

    private final MarksService marksService;
    private final StudentService studentService;

    public MarksController(MarksService marksService, StudentService studentService) {
        this.marksService = marksService;
        this.studentService = studentService;
    }

    @PostMapping("/add")
    public Marks addMarks(@RequestParam int studentId,
                          @RequestParam int math,
                          @RequestParam int science,
                          @RequestParam int english) {
        Student student = studentService.getStudentById(studentId);
        return marksService.addMarks(new Marks(student, math, science, english));
    }

    @GetMapping("/student/{studentId}")
    public List<Marks> getMarksByStudent(@PathVariable int studentId) {
        Student student = studentService.getStudentById(studentId);
        return marksService.getMarksByStudent(student);
    }

    @GetMapping
    public List<Marks> getAllMarks() {
        return marksService.getAllMarks();
    }

    @DeleteMapping("/{id}")
    public void deleteMarks(@PathVariable int id) {
        marksService.deleteMarks(id);
    }
}

