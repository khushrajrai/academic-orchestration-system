package edu.ccrm.service;


import edu.ccrm.domain.*;
import edu.ccrm.exceptions.*;
// import java.util.*;


public class EnrollmentService {
    private final DataStore ds;
    private final int maxCreditsPerSemester = 18;
    public EnrollmentService(DataStore ds){ this.ds = ds; }


    public Enrollment enroll(String studentId, String courseCode) throws DuplicateEnrollmentException, MaxCreditLimitExceededException {
        // check duplicate
        boolean dup = ds.enrollments.stream().anyMatch(e->e.getStudentId().equals(studentId) && e.getCourseCode().equals(courseCode));
        if(dup) throw new DuplicateEnrollmentException("Already enrolled");


        // simple credit check: sum credits of enrolled courses
        int currentCredits = ds.enrollments.stream().filter(e->e.getStudentId().equals(studentId)).mapToInt(e-> {
            Course c = ds.courses.get(e.getCourseCode()); return c==null?0:c.getCredits(); }).sum();
        Course target = ds.courses.get(courseCode);
        if(target==null) throw new IllegalArgumentException("Course not found");
        if(currentCredits + target.getCredits() > maxCreditsPerSemester) throw new MaxCreditLimitExceededException("Credit limit exceeded");


        Enrollment en = new Enrollment(studentId, courseCode);
        ds.enrollments.add(en);
        // mark student object too
        Student st = ds.students.get(studentId);
        if(st!=null) st.enroll(courseCode);
        return en;
    }


    public void recordMarks(String studentId, String courseCode, int marks){
        ds.enrollments.stream().filter(e->e.getStudentId().equals(studentId)&&e.getCourseCode().equals(courseCode)).findFirst().ifPresent(e->e.setMarks(marks));
    }


    public double computeGPA(String studentId){
        return ds.enrollments.stream().filter(e->e.getStudentId().equals(studentId)).mapToDouble(e-> {
            Grade g = e.computeGrade();
            return g==null?0:g.getPoints();
        }).average().orElse(0.0);
    }
}