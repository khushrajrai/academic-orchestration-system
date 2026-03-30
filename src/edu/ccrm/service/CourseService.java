package edu.ccrm.service;


import edu.ccrm.domain.Course;
import edu.ccrm.domain.Semester;
import java.util.*;
import java.util.stream.Collectors;


public class CourseService {
    private final DataStore ds;
    public CourseService(DataStore ds){ this.ds=ds; }
    public Course addCourse(Course c){ ds.courses.put(c.getCode(), c); return c; }
    public Optional<Course> find(String code){ return Optional.ofNullable(ds.courses.get(code)); }
    public Collection<Course> list(){ return ds.courses.values(); }
    public List<Course> filterBy(Semester sem){ return ds.courses.values().stream().filter(c->c.getSemester()==sem).collect(Collectors.toList()); }
}