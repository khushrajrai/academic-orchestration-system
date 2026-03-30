### Evolution of Java (short timeline)
- **1995** → Java 1.0 released by Sun Microsystems  
- **1998** → Java 2 (J2SE, J2EE, J2ME introduced)  
- **2004** → Java 5 (Generics, Annotations, Enums)  
- **2011** → Java 7 (try-with-resources, NIO.2)  
- **2014** → Java 8 (Lambdas, Streams, Date/Time API)  
- **2017** → Java 9 (Modules, JShell)  
- **2021** → Java 17 (LTS release, Records, Sealed Classes)  

---

### Differentiate Java ME vs Java SE vs Java EE
| Edition | Purpose | Example Use Cases |
|---------|---------|-------------------|
| **Java SE (Standard Edition)** | Core Java libraries & JVM for desktop/console apps | Student/course management apps |
| **Java EE (Enterprise Edition)** | Adds APIs for web, enterprise, distributed systems | Banking systems, web servers |
| **Java ME (Micro Edition)** | Lightweight Java for embedded & mobile devices | Old mobile apps, IoT |

---

### Java Architecture (JDK, JRE, JVM)
- **JVM (Java Virtual Machine)** → Executes bytecode (`.class` files).  
- **JRE (Java Runtime Environment)** → JVM + core libraries (for running apps).  
- **JDK (Java Development Kit)** → JRE + compiler (`javac`) and dev tools (for development).  

👉 **Relationship:**  
`JDK ⊃ JRE ⊃ JVM`

## 🔹 Mapping Table: Syllabus Topic → Code Implementation

| Syllabus Topic | File/Class/Method |
|----------------|--------------------|
| Encapsulation | `Student.java` (private fields with getters/setters) |
| Inheritance | `Person.java` (abstract) → `Student.java`, `Instructor.java` |
| Abstraction | `Person.java` (abstract class with abstract methods) |
| Polymorphism | `Transcript printing` in `EnrollmentService.java` and overridden `toString()` methods |
| Interfaces | `Persistable` / `Searchable` (if implemented), service interfaces |
| Enums | `Semester.java`, `Grade.java` |
| Exception Handling | `App.java` (try/catch blocks), `DuplicateEnrollmentException.java`, `MaxCreditLimitExceededException.java` |
| Singleton Pattern | `AppConfig.java` |
| Builder Pattern | `Course.Builder` or `Transcript.Builder` |
| Lambdas & Streams | `CourseService.java` (search/filter with Stream API), comparators for sorting |
| Nested Classes | Example inside `Course.java` or utility classes |
| Recursion | `BackupService.java` (recursive size calculation) |
| File I/O (NIO.2) | `ImportExportService.java`, `BackupService.java` |
| Date/Time API | `Student.java` (enrollment date), `BackupService.java` (timestamped folder) |
| Upcasting / Downcasting | Demonstrated in `Service` classes with `instanceof` checks |
| Assertions | Used for invariants (e.g., non-null IDs, valid credits) |

---

## 🔹 Notes on Assertions

Assertions are used to check assumptions in the code (e.g., non-null IDs, credit limits).  
They can be enabled at runtime with the `-ea` (enable assertions) flag.

### Example
```java
assert studentId != null : "Student ID cannot be null";

# 📖 Usage Guide

This document provides a short guide on how to run the program, use menu options, and sample data files.

## 🔹 Running the Program
- ** Using batch file (Windows)**
  ```cmd
  build.bat
  ### When you run the program, you will see:
--- CCRM Menu ---
1) Students 
2) Courses 
3) Enrollment 
4) Import/Export 
5) Backup demo 
0) Exit
Choose:

🔹 Sample Workflow

Import sample students
4
a
→ Loads from testdata/students.csv

List all students
1
b

Add sample courses
2
c

Enroll a student
3
a
S1
CS101

Record marks
3
b
S1
CS101
85

Print transcript
3
c
S1

Export data
4
b
→ Creates outdata/students.csv, courses.csv, enrollments.csv

Run backup
5
→ Creates a timestamped folder inside backups/