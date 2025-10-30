package com.abhi.sms.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "marks")
public class Marks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    private int math;
    private int science;
    private int english;

    private int totalScore;

    public Marks() {}

    public Marks(Student student, int math, int science, int english) {
        this.student = student;
        this.math = math;
        this.science = science;
        this.english = english;
        this.totalScore = math + science + english;
    }

    public int getId() {
    	return id; 
    }
    
    public void setId(int id) {
    	this.id = id; 
    }
    
    public Student getStudent() { 
    	return student; 
    }
    
    public void setStudent(Student student) { 
    	this.student = student;
    }
    
    public int getMath() { 
    	return math; 
    }
    
    public void setMath(int math) { 
        this.math = math; 
        updateTotal(); 
    }
    
    public int getScience() {
    	return science; 
    }
    
    public void setScience(int science) { 
        this.science = science; 
        updateTotal(); 
    }
    
    public int getEnglish() {
    	return english; 
    }
    
    public void setEnglish(int english) { 
        this.english = english; 
        updateTotal(); 
    }
    public int getTotalScore() { 
    	return totalScore; 
    }

    private void updateTotal() {
        this.totalScore = this.math + this.science + this.english;
    }
}

