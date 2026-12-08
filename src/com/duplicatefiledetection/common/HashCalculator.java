package com.duplicatefiledetection.common;

import java.nio.file.Path;
import java.nio.file.Files;
import java.security.MessageDigest;


public class HashCalculator {

    // This method calculates the sha-256 fingerprint of the file
    public static String calculateHash(Path filePath) throws Exception {
        // Read the file's content as bytes:
        byte[] fileContent = Files.readAllBytes(filePath);

        //Create a SHA-256 MessageDigest object:
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        //Calculate the hash from the file content:
        byte[] hashBytes = digest.digest(fileContent);

        // Create an empty container for the readable hash
        StringBuilder hashString = new StringBuilder();

        // Convert the current byte into hexadecimal
        // and append it to the stringBuilder
        for(byte b : hashBytes){
            hashString.append(String.format("%02x", b));
        }

        return hashString.toString();
    }

}
