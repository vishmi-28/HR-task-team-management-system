package com.examly.springapp.service;

import com.examly.springapp.model.TaskAssignment;
import java.util.List;

public interface TaskAssignmentService {
    TaskAssignment addAssignment(TaskAssignment assignment);
    List<TaskAssignment> getAllAssignments();
    TaskAssignment getAssignmentById(Long id);
    List<TaskAssignment> getAssignmentsByUserId(Long userId);
    List<TaskAssignment> getAssignmentsByTaskId(Long taskId);
    void deleteAssignment(Long id);
}
