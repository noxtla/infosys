package com.example.demo.services.impl;

import com.example.demo.models.Friend;
import com.example.demo.services.interfaces.IProcessService;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Service
public class ProcessServiceImpl implements IProcessService {


    @Override
    public void findFiles() {
        Path directoryPath = Paths.get("find_files");
        List<String> fruits = Arrays.asList("apple", "banana", "orange", "grape", "strawberry", "pineapple");
        try {
            Files.createDirectories(directoryPath);
            for (String fruit : fruits) {
                Path filePath = directoryPath.resolve(fruit + ".txt");
                String content = "This is a file about " + fruit + ".";
                Files.write(filePath, content.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void createFilesForZip() {
        Path directoryPath = Paths.get("files_to_zip");
        try {
            Files.createDirectories(directoryPath);
            for (int i = 1; i <= 30; i++) {
                Path filePath = directoryPath.resolve("file" + i + ".txt");
                String content = "This is the content of file " + i;
                Files.write(filePath, content.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void criticalProcesses() {
        Path directoryPath = Paths.get("critical_processes");
        Path logFilePath = directoryPath.resolve("dummy.txt");

        try {
            Files.createDirectories(directoryPath);
            StringBuilder sb = new StringBuilder();
            for (int i = 1; i <= 300; i++) {
                sb.append("line").append(i).append("|data1|").append("data2|").append(i).append("\n");
            }
            Files.write(logFilePath, sb.toString().getBytes(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void highCpuUsageProcesses() {
        Path directoryPath = Paths.get("cpu_high_process");
        Path logFilePath = directoryPath.resolve("process_results.log");

        try {
            Files.createDirectories(directoryPath);
            List<String> fruits = Arrays.asList("apple", "banana", "orange", "grape", "strawberry", "pineapple");
            Random random = new Random();

            for (int j = 0; j < 10; j++) {
                List<Friend> friends = new ArrayList<>();
                for (int i = 99999; i < 9999999; i++) {
                    String fruit = fruits.get(random.nextInt(fruits.size()));
                    int number = random.nextInt(1000);
                    friends.add(new Friend("friend" + fruit + number, "playing"));
                }

                Map<String, Friend> friendMap = new HashMap<>();
                for (Friend friend : friends) {
                    friendMap.put(friend.getName(), friend);
                }

                String searchName = "friendapple999999";

                // --- List Search ---
                long startTimeList = System.nanoTime();
                boolean foundInList = false;
                for (Friend friend : friends) {
                    if (friend.getName().equals(searchName)) {
                        foundInList = true;
                        break;
                    }
                }
                long endTimeList = System.nanoTime();
                long durationList = endTimeList - startTimeList;
                String listLog = "List search time: " + durationList + " nanoseconds. Found: " + foundInList + "\n";
                Files.write(logFilePath, listLog.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);

                // --- HashMap Search ---
                long startTimeMap = System.nanoTime();
                boolean foundInMap = friendMap.containsKey(searchName);
                long endTimeMap = System.nanoTime();
                long durationMap = endTimeMap - startTimeMap;
                String mapLog = "HashMap search time: " + durationMap + " nanoseconds. Found: " + foundInMap + "\n";
                Files.write(logFilePath, mapLog.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void largeFileProcesses() {
        try {
            File script = new File("fallocate.sh");
            if (!script.exists()) {
                throw new RuntimeException("The fallocate.sh script does not exist.");
            }

            ProcessBuilder pb = new ProcessBuilder("./fallocate.sh");
            pb.inheritIO();
            Process process = pb.start();
            int exitCode = process.waitFor();
            if (exitCode != 0) {
                throw new RuntimeException("Script execution failed with exit code: " + exitCode);
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            throw new RuntimeException("Error executing fallocate.sh script", e);
        }
    }

    @Override
    @Async
    public void multiLineProcesses() {
        Path directoryPath = Paths.get("multiline_processes");
        Path logFilePath = directoryPath.resolve("multiline.txt");

        try {
            Files.createDirectories(directoryPath);
            for (int i = 0; i < 48; i++) {
                String line = "New line at " + LocalDateTime.now() + "\n";
                Files.write(logFilePath, line.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                TimeUnit.SECONDS.sleep(5);
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void headerProcesses() {
        Path directoryPath = Paths.get("header_processes");
        Path logFilePath = directoryPath.resolve("header.txt");

        String logContent = "Header 1\n" +
                "Header 2\n" +
                "Header 3";

        try {
            Files.createDirectories(directoryPath);
            Files.write(logFilePath, logContent.getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void processesWithErrors() {
        Path directoryPath = Paths.get("processes_errors");
        Path logFilePath = directoryPath.resolve("dummy_process.log");

        String logContent = "TRACE: Starting process\n" +
                "ID: 12345\n" +
                "INFO: Process running smoothly\n" +
                "WARN: High memory usage detected\n" +
                "ERROR: NullPointerException at com.example.MyClass.doSomething:42\n" +
                "INFO: Continuing process...\n" +
                "ERROR: Connection timed out to database server.";

        try {
            Files.createDirectories(directoryPath);
            Files.write(logFilePath, logContent.getBytes());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
