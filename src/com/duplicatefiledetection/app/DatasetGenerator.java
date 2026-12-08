package com.duplicatefiledetection.app;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;


public class DatasetGenerator {

    public static Path createDatasetFolder(String folderName) throws IOException{
        Path folder = Path.of(folderName);

        Files.createDirectories(folder);

        return folder;
    }

    public static List<Path> generateUniqueFiles(Path folder, int numOfFiles) throws IOException {
        List<Path> files = new ArrayList<>();

        for(int i =1; i<= numOfFiles; i++){
            String fileName = "Unique" + i + ".txt";

            Path filePath = folder.resolve(fileName);

            String content = "Unique File Number: " + i + "\n" +
                    "This file was generated automatically.\n" +
                    "File ID: " + i + "\n" +
                    "This content is different from other unique files.";

            Files.write(filePath, content.getBytes());

            files.add(filePath);
        }
        return files;
    }

    public static void generateDuplicateFiles(Path folder, List<Path> originalFiles,
            int numberOfGroups) throws IOException {

        for (int i = 0; i < numberOfGroups; i++) {
            Path originalFile = originalFiles.get(i);

            byte[] content = Files.readAllBytes(originalFile);

            for (int j = 1; j <= 4; j++) {
                String fileName = "duplicate" + (i + 1) + "_" + j + ".txt";

                Path duplicatePath = folder.resolve(fileName);

                Files.write(duplicatePath, content);
            }


        }

    }

    public static void generateDataset(String folderName, int totalFiles,
                                       int numOfDuplicateGroups) throws IOException{
        // Create the dataset folder
        Path folder = createDatasetFolder(folderName);

        // Calculate the number of duplicate files
        int duplicateFiles = numOfDuplicateGroups * 4;

        // Calculate the number of unique files
        int originalFilesCount  = totalFiles - duplicateFiles;

        //Generate unique files
        List<Path> originalFiles = generateUniqueFiles(folder, originalFilesCount );

        //Generate duplicate files
        generateDuplicateFiles(folder, originalFiles, numOfDuplicateGroups);
    }
    public static void main(String[] args) throws IOException {

        DatasetGenerator.generateDataset("dataset-100", 100, 10);
        DatasetGenerator.generateDataset("dataset-250", 250, 25);
        DatasetGenerator.generateDataset("dataset-500", 500, 50);

        System.out.println("Dataset generated successfully!");
    }




    }





