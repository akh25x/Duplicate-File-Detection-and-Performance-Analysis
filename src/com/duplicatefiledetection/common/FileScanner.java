package com.duplicatefiledetection.common;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.io.File;


public class FileScanner {
    // This method receives a directory path
    // and returns a list containing the files inside it
    public static List<Path> scanDirectory(Path directory) throws IOException{

        // List of all files inside the folder.
        List<Path> files = new ArrayList<>();

        // Convert the Path into a File object
        // Then get all the files and folders inside the directory
        File[] allFiles = directory.toFile().listFiles();

        // Check if the directory is empty
        if(allFiles != null){

            // Loop through every file inside the directory
            for(File file : allFiles){
                // Check if the current item is a file

                if(file.isFile()) {
                    // Convert the file object into a path
                    // added to the list
                    files.add(file.toPath());
                }
            }
        }
        return files;
    }
}
