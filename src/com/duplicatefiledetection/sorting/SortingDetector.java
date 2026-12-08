package com.duplicatefiledetection.sorting;

import com.duplicatefiledetection.common.FileRecord;
import com.duplicatefiledetection.common.FileVerifier;

import java.util.*;

public class SortingDetector {

    // Sorts files according to their SHA-256 hash
    public static List<FileRecord> sortFiles(List<FileRecord> files){
        //Create a copy of the original list
        List<FileRecord> copy = new ArrayList<>(files);

        // Call the recursive Merge Sort method
        return mergeSort(copy);
    }

    // Finds files that have the same hash and groups them together
    // Since the files are already sorted by hash, files with same hash
    // will be next to each other in the list.
    public static List<List<FileRecord>> findDuplicateCandidates(List<FileRecord> sortedFiles){
        List<List<FileRecord>> duplicateGroups = new ArrayList<>();

        //Start checking from the first file
        int i = 0;

        //Continue until we reach the end of the sorted list
        while (i < sortedFiles.size()){

            // Create a group for files with the same hash.
            List<FileRecord> currentGroup = new ArrayList<>();

            // add the first file of the current group
            currentGroup.add(sortedFiles.get(i));

            // pointer to find the next file of the same hash
            int j = i+1;
            // Continue while the next files have the same hash
            while (j < sortedFiles.size()
                    && sortedFiles.get(i).getHash().equals(sortedFiles.get(j).getHash())){

                // add the file to the current group
                currentGroup.add(sortedFiles.get(j));
                j++;

            }

            // Only save groups that contain more than one file
           if(currentGroup.size() > 1){
               duplicateGroups.add(currentGroup);
           }
           // Move to the beginning of the next group
           i = j;
        }
        return duplicateGroups;
    }

    // Verifies candidate duplicate groups by comparing the actual file contents
    public static List<List<FileRecord>> verifyDuplicateGroups(
            List<List<FileRecord>> candidateGroups) throws Exception{
        //Stores groups that are confirmed to contain identical files
        List<List<FileRecord>> verifiedGroups = new ArrayList<>();

        // Process each candidate group
        for(List<FileRecord> candidateGroup : candidateGroups){
            //Store a new group for verified files
            List<FileRecord> verifiedGroup = new ArrayList<>();

            //Use the first file as the reference file for comparison
            FileRecord firstFile = candidateGroup.get(0);

            //Add the reference file to the verified group
            verifiedGroup.add(firstFile);

            //Loop for the remaining files in the same group
            for(int i = 1; i < candidateGroup.size(); i++){
                //Get the current file to be checked
                FileRecord currentFile = candidateGroup.get(i);

                //Compare the actual contents of the two files
                if(FileVerifier.areFilesIdentical(firstFile.getFilePath(), currentFile.getFilePath())){
                    //add the file if its contents are identical
                    verifiedGroup.add(currentFile);
                }

            }

            //Save the froup only if it contains actual duplicates
            if(verifiedGroup.size() > 1){
                verifiedGroups.add(verifiedGroup);
            }
        }

        return verifiedGroups;

    }





    private static List<FileRecord> mergeSort(List<FileRecord> files) {
        // Base case: If the list has zero or one file.
        if(files.size() <= 1){
            return files;
        }

        //Find the middle of the list
        int middle = files.size() / 2;

        //Create the left half
        List<FileRecord> left = new ArrayList<>(files.subList(0,middle));

        //Create the right half
        List<FileRecord> right = new ArrayList<>(files.subList(middle, files.size()));

        //Sort the left half recursively
        left = mergeSort(left);

        //Sort the right half recursively
        right = mergeSort(right);

        //Merge two sorted lists
        return merge(left, right);
    }

    //Merges two sorted lists
    private static List<FileRecord> merge(List<FileRecord> left, List<FileRecord> right){
        // Create a new list for the result
        List<FileRecord> result = new ArrayList<>();

        // pointer for the left side
        int i = 0;

        // pointer for the right side
        int j = 0;

        //Compare the elements
        while(i < left.size() && j < right.size()){
            //Compare the hashes
            if(left.get(i).getHash().compareTo(right.get(j).getHash()) <= 0){
                //Add the smaller hash from the left list
                result.add(left.get(i));
                i++;
            }
            else{
                // Add the smaller hash from the right list
                result.add(right.get(j));
                j++;
            }
        }
        //Add remaining elements from the left list
        while (i < left.size()){
            result.add(left.get(i));
            i++;
        }

        //Add remaining elements from the right list
        while (j < right.size()){
            result.add(right.get(j));
            j++;
        }

        //return the result
        return result;
    }

}
