package edu.ccrm.domain;


import java.time.LocalDate;


public class Enrollment {
    private final String studentId;
    private final String courseCode;
    private final LocalDate enrolledOn;
    private Integer marks; // nullable


    public Enrollment(String studentId, String courseCode){ this.studentId = studentId; this.courseCode = courseCode; this.enrolledOn = LocalDate.now(); }
    public String getStudentId(){ return studentId; }
    public String getCourseCode(){ return courseCode; }
    public void setMarks(int m){ this.marks = m; }
    public Integer getMarks(){ return marks; }
    public Grade computeGrade(){ if(marks==null) return null; if(marks>=85) return Grade.S; if(marks>=75) return Grade.A; if(marks>=65) return Grade.B; if(marks>=55) return Grade.C; if(marks>=50) return Grade.D; if(marks>=40) return Grade.E; return Grade.F; }
}