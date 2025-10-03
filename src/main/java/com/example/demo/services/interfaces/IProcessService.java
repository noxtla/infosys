package com.example.demo.services.interfaces;


public interface IProcessService {
    
    void findFiles();
    void createFilesForZip();
    void criticalProcesses();
    void highCpuUsageProcesses();
    void largeFileProcesses();
    void multiLineProcesses();
    void headerProcesses();
    void processesWithErrors();
}
