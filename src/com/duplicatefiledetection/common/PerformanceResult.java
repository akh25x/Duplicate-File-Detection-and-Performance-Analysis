package com.duplicatefiledetection.common;

public class PerformanceResult {

    private long executionTime;
    private int hashComparisons;
    private int verificationOperations;
    private long memoryUsage;

    public PerformanceResult(long executionTime, int hashComparisons,
                             int verificationOperations, long memoryUsage) {
        this.executionTime = executionTime;
        this.hashComparisons = hashComparisons;
        this.verificationOperations = verificationOperations;
        this.memoryUsage = memoryUsage;
    }


}
