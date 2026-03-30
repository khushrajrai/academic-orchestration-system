package edu.ccrm.service;


import edu.ccrm.domain.Student;
import java.util.*;


public class StudentService {
    private final DataStore ds;
    public StudentService(DataStore ds){ this.ds = ds; }


    public Student addStudent(String id, String name, String email){ Student s = new Student(id,name,email); ds.students.put(id,s); return s; }
    public Optional<Student> find(String id){ return Optional.ofNullable(ds.students.get(id)); }
    public Collection<Student> all(){ return ds.students.values(); }
}