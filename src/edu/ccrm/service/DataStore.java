package edu.ccrm.service;


import edu.ccrm.domain.*;
import java.util.*;


/**
* Simple in-memory datastore (demonstrates Singleton-like usage via single shared instance in App).
*/
public class DataStore {
    public final Map<String, Student> students = new HashMap<>();
    public final Map<String, Instructor> instructors = new HashMap<>();
    public final Map<String, Course> courses = new HashMap<>();
    public final List<Enrollment> enrollments = new ArrayList<>();
}