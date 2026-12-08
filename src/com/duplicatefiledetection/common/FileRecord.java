package com.duplicatefiledetection.common;

import java.nio.file.Path;

public class FileRecord {

    private Path filePath;

    //Stores the SHA-256 fingerprint of the file
    private String hash;

    //Constructors:
    public FileRecord(){
    }

    public FileRecord(Path filePath, String hash){
        this.filePath = filePath;
        this.hash = hash;
    }


    // Getters
    public Path getFilePath() {
        return filePath;
    }

    public String getHash() {
        return hash;
    }
}
