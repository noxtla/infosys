package com.example.demo.controllers;

import com.example.demo.services.interfaces.IProcessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/processes")
public class ProcessController {

    @Autowired
    private IProcessService processService;

    @PostMapping("/find-files")
    public ResponseEntity<Void> findFiles() {
        processService.findFiles();
        return ResponseEntity.ok().build();
    }

    @PostMapping("/create-zip-files")
    public ResponseEntity<Void> createFilesForZip() {
        processService.createFilesForZip();
        return ResponseEntity.ok().build();
    }

    @PostMapping("/critical-process")
    public ResponseEntity<Void> criticalProcess() {
        processService.criticalProcesses();
        return ResponseEntity.ok().build();
    }

    @PostMapping("/high-cpu-usage")
    public ResponseEntity<Void> highCpuUsage() {
        processService.highCpuUsageProcesses();
        return ResponseEntity.ok().build();
    }

    @PostMapping("/generate-error-log")
    public ResponseEntity<Void> generateErrorLog() {
        processService.processesWithErrors();
        return ResponseEntity.ok().build();
    }

    @PostMapping("/generate-header")
    public ResponseEntity<Void> generateHeader() {
        processService.headerProcesses();
        return ResponseEntity.ok().build();
    }

    @PostMapping("/generate-multiline")
    public ResponseEntity<Void> generateMultiline() {
        processService.multiLineProcesses();
        return ResponseEntity.ok().build();
    }

    @PostMapping("/generate-large-file")
    public ResponseEntity<Void> generateLargeFile() {
        processService.largeFileProcesses();
        return ResponseEntity.ok().build();
    }
}
