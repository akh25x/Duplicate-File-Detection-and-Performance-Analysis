package com.duplicatefiledetection.app;

import java.io.IOException;

import com.duplicatefiledetection.common.FileRecord;
import com.duplicatefiledetection.common.FileScanner;
import com.duplicatefiledetection.common.FileVerifier;
import com.duplicatefiledetection.common.HashCalculator;
import com.duplicatefiledetection.hashmap.HashMapDetector;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class HashMapMain {

    public static void main(String[] args) throws Exception{
        System.out.println("===== HashMap Performance Testing =====");

        // =========================================
        // 1. Scan the directory
        // =========================================

        Path folder = Path.of("dataset-500");

        List<Path> scannedFiles = FileScanner.scanDirectory(folder);

        System.out.println("Files found: " + scannedFiles.size());


        // =========================================
        // 2. Calculate SHA-256 hashes
        // =========================================

        List<FileRecord> records = new ArrayList<>();

        for (Path file : scannedFiles) {

            String hash = HashCalculator.calculateHash(file);

            FileRecord record = new FileRecord(file, hash);

            records.add(record);
        }


        // =========================================
        // 3. HASHMAP Grouping + Candidate Detection
        // =========================================


        long groupingStartTime = System.nanoTime();

        HashMap<String, ArrayList<FileRecord>> groups =
                HashMapDetector.groupFiles(records);

        // Extract duplicate candidate groups
        List<List<FileRecord>> candidateGroups = new ArrayList<>();

        for (ArrayList<FileRecord> group : groups.values()) {
            if (group.size() > 1) {
                candidateGroups.add(group);
            }
        }

        long groupingEndTime = System.nanoTime();

        long groupingTime = groupingEndTime - groupingStartTime;


        // =========================================
        // 4. Duplicate Verification
        // =========================================

        long verificationStartTime = System.nanoTime();

        List<List<FileRecord>> hashmapVerifiedGroups =
                new ArrayList<>();

        int hashmapFilesInDuplicates = 0;

        for (List<FileRecord> group : candidateGroups) {

            List<FileRecord> verifiedGroup = new ArrayList<>();

            FileRecord referenceFile = group.get(0);
            verifiedGroup.add(referenceFile);

            for (int i = 1; i < group.size(); i++) {

                FileRecord currentFile = group.get(i);

                boolean identical = FileVerifier.areFilesIdentical(
                        referenceFile.getFilePath(),
                        currentFile.getFilePath()
                );

                if (identical) {
                    verifiedGroup.add(currentFile);
                }
            }

            if (verifiedGroup.size() > 1) {
                hashmapVerifiedGroups.add(verifiedGroup);
                hashmapFilesInDuplicates += verifiedGroup.size();
            }
        }

        long verificationEndTime = System.nanoTime();

        long verificationTime =
                verificationEndTime - verificationStartTime;



        // =========================================
        // 5. HASHMAP STATISTICS
        // =========================================

        int hashmapDuplicateGroups =
                hashmapVerifiedGroups.size();

        int hashmapUniqueFiles =
                records.size() - hashmapFilesInDuplicates;

        System.out.println("\n===== HashMap Approach =====");

        System.out.println("Total Hash Groups: " + groups.size());

        System.out.println("\n===== HashMap Duplicate Groups =====");

        for (List<FileRecord> group : hashmapVerifiedGroups) {

            System.out.println("\nDuplicate Group:");

            for (FileRecord record : group) {

                System.out.println(
                        record.getFilePath().getFileName()
                );
            }
        }

        System.out.println("\n===== HashMap Statistics =====");

        System.out.println("Total Files: " + records.size());

        System.out.println(
                "Duplicate Groups: " + hashmapDuplicateGroups
        );

        System.out.println(
                "Files Involved in Duplicates: "
                        + hashmapFilesInDuplicates
        );

        System.out.println(
                "Unique Files: " + hashmapUniqueFiles
        );

        // Performance Results
        long totalTime = groupingTime + verificationTime;

        System.out.println("\n===== HashMap Performance Results =====");

        System.out.println("Grouping Time: "
                + groupingTime / 1_000_000.0 + " ms");

        System.out.println("Verification Time: "
                + verificationTime / 1_000_000.0 + " ms");

        System.out.println("Total Execution Time: "
                + totalTime / 1_000_000.0 + " ms");


    }
    }

