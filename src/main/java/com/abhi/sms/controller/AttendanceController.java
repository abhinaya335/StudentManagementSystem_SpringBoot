package com.abhi.sms.controller;

import com.abhi.sms.entity.Attendance;
import com.abhi.sms.entity.Student;
import com.abhi.sms.service.AttendanceService;
import com.abhi.sms.service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final StudentService studentService;

    public AttendanceController(AttendanceService attendanceService, StudentService studentService) {
        this.attendanceService = attendanceService;
        this.studentService = studentService;
    }

    @PostMapping("/mark")
    public Attendance markAttendance(@RequestParam int studentId,
                                     @RequestParam String date,
                                     @RequestParam boolean present) {
        Student student = studentService.getStudentById(studentId);
        return attendanceService.markAttendance(student, LocalDate.parse(date), present);
    }

    @GetMapping("/student/{studentId}")
    public List<Attendance> getAttendanceByStudent(@PathVariable int studentId) {
        Student student = studentService.getStudentById(studentId);
        return attendanceService.getAttendanceByStudent(student);
    }

    @GetMapping("/date")
    public List<Attendance> getAttendanceByDate(@RequestParam String date) {
        return attendanceService.getAttendanceByDate(LocalDate.parse(date));
    }

    @GetMapping
    public List<Attendance> getAllAttendance() {
        return attendanceService.getAllAttendance();
    }
}
