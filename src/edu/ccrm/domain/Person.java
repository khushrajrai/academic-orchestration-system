package edu.ccrm.domain;


import java.time.LocalDate;


/** Abstract Person: demonstrates abstraction and inheritance */
public abstract class Person {
protected final String id;
protected String fullName;
protected String email;
protected LocalDate createdOn;


public Person(String id, String fullName, String email) {
assert id != null;
this.id = id;
this.fullName = fullName;
this.email = email;
this.createdOn = LocalDate.now();
}


public String getId() { return id; }
public String getFullName(){ return fullName; }
public String getEmail(){ return email; }


public abstract String profile();
}