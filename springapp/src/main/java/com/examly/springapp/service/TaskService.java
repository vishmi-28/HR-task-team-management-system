package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Task;

public interface TaskService {
    Task createTask(Task task);
    List<Task> getAllTasks();
    Task getTaskById(Long id);
    Task updateTask(Long id, Task task);
    Task updateTaskStatus(Long id, String status);
    void deleteTask(Long id);
    List<Task> getTasksByUser(Long userId);
    List<Task> getTasksByStatus(String status);
}
