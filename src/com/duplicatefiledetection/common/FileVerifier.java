package com.duplicatefiledetection.common;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;


public class FileVerifier {

    //This method verifies all files inside a candidate group
    // and returns groups containing truly identical files
    public static boolean areFilesIdentical(Path file1, Path file2) throws Exception{

        //read the content of the first file
        byte[] content1 = Files.readAllBytes(file1);

        //read the content of the second file
        byte[] content2 = Files.readAllBytes(file2);

        // Compare the content
        return Arrays.equals(content1, content2);
    }
}
