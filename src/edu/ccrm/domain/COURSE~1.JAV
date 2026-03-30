package edu.ccrm.domain;


/** Demonstrates Builder pattern and immutability for some fields */
public class Course {
    private final String code;
    private final String title;
    private final int credits;
    private final Semester semester;
    private String instructorId;
    private String department;


    private Course(Builder b){ this.code=b.code; this.title=b.title; this.credits=b.credits; this.semester=b.semester; this.instructorId=b.instructorId; this.department=b.department; }


    public String getCode(){ return code; }
    public String getTitle(){ return title; }
    public int getCredits(){ return credits; }
    public Semester getSemester(){ return semester; }
    public String getInstructorId(){ return instructorId; }
    public String getDepartment(){ return department; }


    @Override
    public String toString(){ return String.format("Course[%s - %s (%dcr) %s dept=%s inst=%s]", code, title, credits, semester, department, instructorId); }


    public static class Builder {
        private final String code;
        private final String title;
        private int credits = 3;
        private Semester semester = Semester.FALL;
        private String instructorId;
        private String department;
        public Builder(String code, String title){ this.code = code; this.title = title; }
        public Builder credits(int c){ this.credits=c; return this; }
        public Builder semester(Semester s){ this.semester=s; return this; }
        public Builder instructor(String id){ this.instructorId=id; return this; }
        public Builder department(String d){ this.department=d; return this; }
        public Course build(){ return new Course(this); }
    }
}