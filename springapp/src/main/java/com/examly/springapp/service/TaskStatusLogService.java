package com.examly.springapp.service;

import com.examly.springapp.model.TaskStatusLog;
import java.util.List;

public interface TaskStatusLogService {
    TaskStatusLog addStatusLog(TaskStatusLog statusLog);
    List<TaskStatusLog> getAllStatusLogs();
    TaskStatusLog getStatusLogById(Long id);
    List<TaskStatusLog> getLogsByTaskId(Long taskId);
    List<TaskStatusLog> getLogsByOldStatus(String oldStatus);
}
