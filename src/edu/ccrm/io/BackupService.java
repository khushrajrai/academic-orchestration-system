package edu.ccrm.io;


import java.io.IOException;
import java.nio.file.*;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;


public class BackupService {
    public Path createBackup(Path srcDir, Path destRoot) throws IOException {
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Path dest = destRoot.resolve("backup_"+stamp);
        Files.createDirectories(dest);
        try (var walker = Files.walk(srcDir)){
            walker.forEach(p->{
                try{
                    Path rel = srcDir.relativize(p);
                    Path target = dest.resolve(rel);
                    if(Files.isDirectory(p)) Files.createDirectories(target);
                    else Files.copy(p, target);
                }catch(IOException ex){ /* ignore small errors for demo */ }
            });
        }
        return dest;
    }


    public long dirSize(Path root) throws IOException{
        try(var s = Files.walk(root)){
            return s.filter(Files::isRegularFile).mapToLong(p-> {
                try{return Files.size(p);}catch(IOException e){return 0L;}
            }).sum();
        }
    }
}
