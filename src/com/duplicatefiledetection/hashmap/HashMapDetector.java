package com.duplicatefiledetection.hashmap;

import com.duplicatefiledetection.common.FileRecord;

import java.util.*;

public class HashMapDetector {

    //This method groups files according to their sha-256 hash
    public static HashMap<String, ArrayList<FileRecord>> groupFiles(List<FileRecord> files){
        //Create a HashMap to store file groups:
        HashMap<String, ArrayList<FileRecord>> groups = new HashMap<>();

        // Loop through every FileRecord
        for(FileRecord file : files){

            //Get the hash of the current file
            String hash = file.getHash();

            //Check if this hash already exists in the hashmap:
            if(!groups.containsKey(hash)){
                //if it does not exist, create a new empty list
                groups.put(hash, new ArrayList<>());
            }
            // add the current file to the list associated with its hash
            groups.get(hash).add(file);
        }

        return groups;
    }
}
