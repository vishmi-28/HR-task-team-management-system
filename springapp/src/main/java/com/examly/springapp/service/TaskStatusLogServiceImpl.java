package com.examly.springapp.service;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.repository.TaskStatusLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskStatusLogServiceImpl implements TaskStatusLogService {
    
    @Autowired
    private TaskStatusLogRepository taskStatusLogRepository;
    
    @Override
    public TaskStatusLog addStatusLog(TaskStatusLog statusLog) {
        return taskStatusLogRepository.save(statusLog);
    }
    
    @Override
    public List<TaskStatusLog> getAllStatusLogs() {
        return taskStatusLogRepository.findAll();
    }
    
    @Override
    public TaskStatusLog getStatusLogById(Long id) {
        return taskStatusLogRepository.findById(id).orElse(null);
    }
    
    @Override
    public List<TaskStatusLog> getLogsByTaskId(Long taskId) {
        return taskStatusLogRepository.findByTaskId(taskId);
    }
    
    @Override
    public List<TaskStatusLog> getLogsByOldStatus(String oldStatus) {
        return taskStatusLogRepository.findByOldStatus(oldStatus);
    }
}
