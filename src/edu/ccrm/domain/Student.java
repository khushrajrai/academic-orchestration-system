package edu.ccrm.domain;


import java.time.LocalDate;
import java.util.*;


/** Student class: demonstrates encapsulation, toString override, immutability of id */
public class Student extends Person {
    public enum Status { ACTIVE, INACTIVE }
    private Status status = Status.ACTIVE;
    private final List<String> enrolledCourseCodes = new ArrayList<>();
    private LocalDate dob;


public Student(String id, String name, String email) {
    super(id, name, email);
}


public List<String> getEnrolledCourseCodes(){ return Collections.unmodifiableList(enrolledCourseCodes); }
public void enroll(String courseCode){ if(!enrolledCourseCodes.contains(courseCode)) enrolledCourseCodes.add(courseCode); }
public void unenroll(String courseCode){ enrolledCourseCodes.remove(courseCode); }
public void deactivate(){ status = Status.INACTIVE; }
public Status getStatus(){ return status; }


@Override
public String profile(){
    return String.format("Student[id=%s,name=%s,email=%s,status=%s,enrolled=%s]",
            id, fullName, email, status, enrolledCourseCodes);
    }


    @Override
    public String toString(){ return profile(); }
}