package com.duplicatefiledetection.app;


import com.duplicatefiledetection.common.FileRecord;
import com.duplicatefiledetection.common.FileScanner;
import com.duplicatefiledetection.common.HashCalculator;
import com.duplicatefiledetection.sorting.SortingDetector;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SortingMain {

    public static void main(String[] args) throws Exception{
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
        // 5. SORTING APPROACH
        // =========================================

        // Measure Sorting and Candidate Detection
        long sortingStartTime = System.nanoTime();

        List<FileRecord> sortedRecords =
                SortingDetector.sortFiles(records);

        List<List<FileRecord>> candidateGroups =
                SortingDetector.findDuplicateCandidates(sortedRecords);

        long sortingEndTime = System.nanoTime();

        long sortingTime = sortingEndTime - sortingStartTime;


        // Measure Duplicate Verification
        long verificationStartTime = System.nanoTime();

        List<List<FileRecord>> verifiedGroups =
                SortingDetector.verifyDuplicateGroups(candidateGroups);

        long verificationEndTime = System.nanoTime();

        long verificationTime =
                verificationEndTime - verificationStartTime;

        // =========================================
        // 6. SORTING STATISTICS
        // =========================================

        int sortingDuplicateGroups = verifiedGroups.size();

        int sortingFilesInDuplicates = 0;

        for (List<FileRecord> group : verifiedGroups) {

            sortingFilesInDuplicates += group.size();
        }

        int sortingUniqueFiles =
                records.size() - sortingFilesInDuplicates;


        // =========================================
        // 7. DISPLAY SORTING RESULTS
        // =========================================

        System.out.println(
                "\n===== Sorting Approach: Duplicate Groups ====="
        );

        for (List<FileRecord> group : verifiedGroups) {

            System.out.println("\nDuplicate Group:");

            for (FileRecord record : group) {

                System.out.println(
                        record.getFilePath().getFileName()
                );
            }
        }

        System.out.println("\n===== Sorting Statistics =====");

        System.out.println("Total Files: " + records.size());

        System.out.println(
                "Duplicate Groups: " + sortingDuplicateGroups
        );

        System.out.println(
                "Files Involved in Duplicates: "
                        + sortingFilesInDuplicates
        );

        System.out.println(
                "Unique Files: " + sortingUniqueFiles
        );


        // =========================================
        // 8. PERFORMANCE RESULTS
        // =========================================

        // Performance Results
        long totalTime = sortingTime + verificationTime;

        System.out.println("\n===== Sorting Performance Results =====");

        System.out.println("Sorting and Candidate Detection Time: "
                + sortingTime / 1_000_000.0 + " ms");

        System.out.println("Verification Time: "
                + verificationTime / 1_000_000.0 + " ms");

        System.out.println("Total Execution Time: "
                + totalTime / 1_000_000.0 + " ms");
    }

}

