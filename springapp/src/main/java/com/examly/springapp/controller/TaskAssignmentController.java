package com.examly.springapp.controller;

import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.service.TaskAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {

    @Autowired
    private TaskAssignmentService taskAssignmentService;
    
    @PostMapping
    public ResponseEntity<TaskAssignment> addAssignment(@RequestBody TaskAssignment assignment) {
        return ResponseEntity.status(201).body(taskAssignmentService.addAssignment(assignment));
    }
    
    @GetMapping
    public ResponseEntity<List<TaskAssignment>> getAllAssignments() {
        return ResponseEntity.ok(taskAssignmentService.getAllAssignments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskAssignment> getAssignmentById(@PathVariable Long id) {
        TaskAssignment assignment = taskAssignmentService.getAssignmentById(id);
        if (assignment == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(assignment);
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getAssignmentsByUserId(@PathVariable Long userId) {
        List<TaskAssignment> assignments = taskAssignmentService.getAssignmentsByUserId(userId);
        if (assignments.isEmpty()) {
            return ResponseEntity.status(204).body("No assignments found for user id: " + userId);
        }
        return ResponseEntity.ok(assignments);
    }
    
    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskAssignment>> getAssignmentsByTaskId(@PathVariable Long taskId) {
        return ResponseEntity.ok(taskAssignmentService.getAssignmentsByTaskId(taskId));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignment(@PathVariable Long id) {
        taskAssignmentService.deleteAssignment(id);
        return ResponseEntity.noContent().build();
    }
}
