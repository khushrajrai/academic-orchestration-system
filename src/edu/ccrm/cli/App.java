package edu.ccrm.cli;


import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.*;
import edu.ccrm.io.*;
import edu.ccrm.service.*;
import edu.ccrm.util.Validators;


import java.nio.file.Path;
import java.util.*;
import java.io.IOException;



public class App {
    private final DataStore ds = new DataStore();
    private final StudentService ss = new StudentService(ds);
    private final CourseService cs = new CourseService(ds);
    private final EnrollmentService es = new EnrollmentService(ds);
    private final ImportExportService ioService = new ImportExportService(ds);
    private final BackupService backupService = new BackupService();


    private final Scanner in = new Scanner(System.in);


    public static void main(String[] args) throws Exception {   
        new App().run();
    }


    private void run() throws Exception {
        AppConfig cfg = AppConfig.getInstance();
        System.out.println("CCRM started. Data folder: " + cfg.getDataFolder());


        mainLoop:
        while(true){
            showMenu();
            String choice = in.nextLine().trim();
            switch(choice){
                case "1": manageStudents(); break;
                case "2": manageCourses(); break;
                case "3": manageEnrollment(); break;
                case "4": importExport(); break;
                case "5": backupDemo(); break;
                case "0": System.out.println("Bye!"); break mainLoop;
                default: System.out.println("Unknown");
            }
        }
    }


    private void showMenu(){
        System.out.println("\n--- CCRM Menu ---\n1) Students 2) Courses 3) Enrollment 4) Import/Export 5) Backup demo 0) Exit\nChoose:");
    }


    private void manageStudents(){
        System.out.println("Student management: a) add b) list\n");
        String c = in.nextLine().trim();
        if(c.equals("a")){
            System.out.print("id: "); String id=in.nextLine().trim();
            System.out.print("name: "); String name=in.nextLine().trim();
            System.out.print("email: "); String email=in.nextLine().trim();
            if(!Validators.isEmail(email)) System.out.println("Invalid email");
            else { ss.addStudent(id,name,email); System.out.println("Added"); }
        } else if(c.equals("b")){
            ds.students.values().forEach(System.out::println);
        }
    }


    private void manageCourses(){
        System.out.println("Courses: a)add b)list c)add-sample");
        String c = in.nextLine().trim();
        if(c.equals("a")){
            System.out.print("code: "); String code=in.nextLine().trim();
            System.out.print("title: "); String title=in.nextLine().trim();
            Course course = new Course.Builder(code,title).build();
            cs.addCourse(course); System.out.println("Added");
        } else if(c.equals("b")){
            cs.list().forEach(System.out::println);
        } else if(c.equals("c")){
            cs.addCourse(new Course.Builder("CS101","Intro to CS").credits(4).semester(Semester.FALL).department("CSE").build());
            cs.addCourse(new Course.Builder("MA101","Calculus").credits(3).semester(Semester.FALL).department("Math").build());
            System.out.println("Sample courses added");
        }
    }


    private void manageEnrollment(){
        System.out.println("Enrollment: a)enroll b)record-marks c)transcript");
        String c = in.nextLine().trim();
        if(c.equals("a")){
            System.out.print("studentId: "); String sid=in.nextLine().trim();
            System.out.print("courseCode: "); String cc=in.nextLine().trim();
            try { es.enroll(sid, cc); System.out.println("Enrolled"); }
            catch(Exception e){ System.out.println("Error: " + e.getMessage());}
        } else if(c.equals("b")){
            System.out.print("studentId: "); String sid=in.nextLine().trim();
            System.out.print("courseCode: "); String cc=in.nextLine().trim();
            System.out.print("marks: "); int m=Integer.parseInt(in.nextLine().trim());
            es.recordMarks(sid, cc, m);
            System.out.println("Marks recorded");
        } else if(c.equals("c")){
            System.out.print("studentId: "); String sid=in.nextLine().trim();
            double gpa = es.computeGPA(sid);
            System.out.println("GPA (avg grade points): "+gpa);
        }
    }


    private void importExport(){
        System.out.println("Import/Export: a)import-sample b)export-students");
        String c = in.nextLine().trim();
        if(c.equals("a")){
            try{
                Path p = Path.of("testdata/students.csv");
                ioService.importStudents(p);
                System.out.println("Imported from "+p);
            }catch(IOException ex){ System.out.println("IO error: "+ex.getMessage()); }
        } else if(c.equals("b")){
            try{
                Path out = Path.of("out/export_students.csv");
                ioService.exportStudents(out);
                System.out.println("Exported to "+out);
            }catch(IOException ex){ System.out.println("IO error: "+ex.getMessage()); }
        }
    }   


    private void backupDemo(){
        try{
            Path src = Path.of("out");
            Path root = Path.of("out_backups");
            Path bk = backupService.createBackup(src, root);
            long size = backupService.dirSize(bk);
            System.out.println("Backup created at "+bk+" size(bytes)="+size);
        }catch(Exception ex){ System.out.println("Backup failed: "+ex.getMessage()); }
    }   
}