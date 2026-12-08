
package com.duplicatefiledetection.app;

import com.duplicatefiledetection.common.FileRecord;
import com.duplicatefiledetection.common.FileScanner;
import com.duplicatefiledetection.common.FileVerifier;
import com.duplicatefiledetection.common.HashCalculator;
import com.duplicatefiledetection.hashmap.HashMapDetector;
import com.duplicatefiledetection.sorting.SortingDetector;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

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
        // 3. HASHMAP APPROACH
        // =========================================

        long hashmapStartTime = System.nanoTime();

        // Group files using HashMap
        HashMap<String, ArrayList<FileRecord>> groups =
                HashMapDetector.groupFiles(records);

        // Store verified duplicate groups
        List<List<FileRecord>> hashmapVerifiedGroups =
                new ArrayList<>();

        int hashmapFilesInDuplicates = 0;

        // Verify duplicate candidates
        for (String hash : groups.keySet()) {

            ArrayList<FileRecord> group = groups.get(hash);

            if (group.size() > 1) {

                ArrayList<FileRecord> verifiedGroup =
                        new ArrayList<>();

                FileRecord referenceFile = group.get(0);

                verifiedGroup.add(referenceFile);

                for (int i = 1; i < group.size(); i++) {

                    FileRecord currentFile = group.get(i);

                    boolean identical =
                            FileVerifier.areFilesIdentical(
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
        }

        // Stop HashMap measurement
        long hashmapEndTime = System.nanoTime();

        long hashmapExecutionTime =
                hashmapEndTime - hashmapStartTime;


        // =========================================
        // 4. HASHMAP STATISTICS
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


        // =========================================
        // 5. SORTING APPROACH
        // =========================================

        long sortingStartTime = System.nanoTime();

        // Sort files using Merge Sort
        List<FileRecord> sortedRecords =
                SortingDetector.sortFiles(records);

        // Find duplicate candidates
        List<List<FileRecord>> candidateGroups =
                SortingDetector.findDuplicateCandidates(sortedRecords);

        // Verify duplicate candidates
        List<List<FileRecord>> verifiedGroups =
                SortingDetector.verifyDuplicateGroups(candidateGroups);

        // Stop Sorting measurement
        long sortingEndTime = System.nanoTime();

        long sortingExecutionTime =
                sortingEndTime - sortingStartTime;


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

        System.out.println("\n===== Performance Results =====");

        System.out.println(
                "HashMap Execution Time: "
                        + hashmapExecutionTime + " ns"
        );

        System.out.println(
                "Sorting Execution Time: "
                        + sortingExecutionTime + " ns"
        );

        System.out.println(
                "HashMap Execution Time: "
                        + (hashmapExecutionTime / 1_000_000.0) + " ms"
        );

        System.out.println(
                "Sorting Execution Time: "
                        + (sortingExecutionTime / 1_000_000.0) + " ms"
        );
    }


}
