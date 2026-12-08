# Duplicate File Detection and Performance Analysis

## 1. Project Overview

This project is a Java-based Duplicate File Detection System that compares two approaches for identifying duplicate files:

- **HashMap-Based Approach**
- **Sorting-Based Approach using Merge Sort**

Both approaches use SHA-256 hashing to identify potential duplicate files. The system then verifies candidate files by comparing their actual contents to ensure accurate duplicate detection.

The project also evaluates the performance and time complexity of both approaches using datasets of different sizes.

## 2. Project Objectives

- Detect duplicate files using SHA-256 hashing.
- Implement a HashMap-based detection approach.
- Implement a Sorting-based approach using Merge Sort.
- Verify duplicate candidates by comparing file contents.
- Measure and compare the execution time of both approaches.
- Analyze the performance and time complexity as dataset size increases.

## 3. Algorithms and Techniques

### HashMap-Based Approach

The system calculates the SHA-256 hash of each file and uses a HashMap to group files with matching hashes.

**Average Time Complexity:** O(n)

**Worst-Case Time Complexity:** O(n²)

### Sorting-Based Approach

The system calculates file hashes, sorts the file records using Merge Sort, and scans adjacent records to identify files with matching hashes.

**Time Complexity:** O(n log n)

### Duplicate Verification

After identifying potential duplicates, the system compares the actual contents of the files using byte-level comparison.

This additional step helps ensure that files are truly identical.

## 4. Dataset Description

The project uses automatically generated datasets with three different sizes:

- 100 files
- 250 files
- 500 files

Each dataset contains groups of duplicate files and individual non-duplicate files.

Each duplicate group contains five identical files: one original file and four copies.

## 5. Performance Analysis

The execution time was measured using `System.nanoTime()`.

Five trials were conducted for each dataset size and approach, and the average execution time was calculated.

File scanning and SHA-256 hash calculation were excluded from the measured execution time.

### Average Execution Time (Milliseconds)

| Dataset Size | Approach | Phase 1 | Phase 2 | Total |
|---|---|---:|---:|---:|
| 100 | HashMap | 0.8172 | 11.1291 | 11.9463 |
| 100 | Sorting | 1.9927 | 12.4081 | 14.4008 |
| 250 | HashMap | 1.8909 | 37.9293 | 39.8201 |
| 250 | Sorting | 3.9113 | 34.2714 | 38.1827 |
| 500 | HashMap | 1.3264 | 41.8112 | 43.1376 |
| 500 | Sorting | 4.1052 | 41.8162 | 45.9214 |

**Phase 1:** Grouping or sorting and identifying duplicate candidates.

**Phase 2:** Verifying candidate files by comparing their contents.

**Total:** Phase 1 + Phase 2.

## 6. Technologies Used

- Java
- SHA-256
- HashMap
- Merge Sort
- File I/O
- Java Collections
- `System.nanoTime()` for performance measurement

## 7. Conclusion

The experimental results show that the HashMap-based approach generally performs faster during the candidate detection phase.

However, the Sorting-based approach also provides competitive overall performance, particularly when considering the verification phase.

The project demonstrates how different data structures and algorithms affect the performance of duplicate file detection systems.
