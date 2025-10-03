package com.example.demo.controllers;

import com.example.demo.services.interfaces.IProcessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/process")
public class ProcessController {

    @Autowired
    private IProcessService processService;

    @GetMapping("/find-files")
    public void findFiles() {
        processService.findFiles();
    }

    @GetMapping("/create-files-for-zip")
    public void createFilesForZip() {
        processService.createFilesForZip();
    }

    @GetMapping("/critical-processes")
    public void criticalProcesses() {
        processService.criticalProcesses();
    }

    @GetMapping("/high-cpu-usage-processes")
    public void highCpuUsageProcesses() {
        processService.highCpuUsageProcesses();
    }

    @GetMapping("/large-file-processes")
    public void largeFileProcesses() {
        processService.largeFileProcesses();
    }

    @GetMapping("/multi-line-processes")
    public void multiLineProcesses() {
        processService.multiLineProcesses();
    }

    @GetMapping("/header-processes")
    public void headerProcesses() {
        processService.headerProcesses();
    }

    @GetMapping("/processes-with-errors")
    public void processesWithErrors() {
        processService.processesWithErrors();
    }
}
