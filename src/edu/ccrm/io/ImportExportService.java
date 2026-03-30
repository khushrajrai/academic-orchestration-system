package edu.ccrm.io;


import edu.ccrm.domain.*;
import edu.ccrm.service.DataStore;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.stream.Stream;


/** Minimal import/export using NIO.2 and Streams */
public class ImportExportService {
    private final DataStore ds;
    public ImportExportService(DataStore ds){ this.ds=ds; }


    // CSV format: id,fullName,email
    public void importStudents(Path p) throws IOException{
        try(Stream<String> lines = Files.lines(p, StandardCharsets.UTF_8)){
            lines.filter(l->!l.isBlank()).forEach(l->{
                String[] tokens = l.split(",");
                if(tokens.length>=3){ ds.students.put(tokens[0].trim(), new Student(tokens[0].trim(), tokens[1].trim(), tokens[2].trim())); }
            });
        }
    }


    public void exportStudents(Path out) throws IOException{
        Files.createDirectories(out.getParent());
        StringBuilder sb = new StringBuilder();
        ds.students.values().forEach(s-> sb.append(String.join(",", s.getId(), s.getFullName(), s.getEmail())).append("\n"));
        Files.write(out, sb.toString().getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }
}