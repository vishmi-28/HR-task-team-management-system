package com.examly.springapp.controller;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.service.TaskStatusLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {

    @Autowired
    private TaskStatusLogService taskStatusLogService;
    
    @PostMapping
    public ResponseEntity<TaskStatusLog> addStatusLog(@RequestBody TaskStatusLog statusLog) {
        return ResponseEntity.status(201).body(taskStatusLogService.addStatusLog(statusLog));
    }
    
    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getAllStatusLogs() {
        return ResponseEntity.ok(taskStatusLogService.getAllStatusLogs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusLog> getStatusLogById(@PathVariable Long id) {
        TaskStatusLog statusLog = taskStatusLogService.getStatusLogById(id);
        if (statusLog == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(statusLog);
    }
    
    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskStatusLog>> getLogsByTask(@PathVariable Long taskId) {
        List<TaskStatusLog> logs = taskStatusLogService.getLogsByTaskId(taskId);
        return ResponseEntity.ok(logs);
    }
    
    @GetMapping("/old/{oldStatus}")
    public ResponseEntity<?> getLogsByOldStatus(@PathVariable String oldStatus) {
        List<TaskStatusLog> logs = taskStatusLogService.getLogsByOldStatus(oldStatus);
        if (logs.isEmpty()) {
            return ResponseEntity.status(204).body("No logs found with oldStatus: " + oldStatus);
        }
        return ResponseEntity.ok(logs);
    }
}
