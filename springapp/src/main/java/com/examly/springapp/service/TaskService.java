package com.examly.springapp.service;

import com.examly.springapp.model.Task;
import java.util.List;

public interface TaskService {
    Task saveTask(Task task);
    List<Task> getAllTasks();
    Task getTaskById(Long id);
    Task updateTask(Long id, Task task);
    void deleteTask(Long id);
    Task updateTaskStatus(Long id, String status);
    List<Task> getTasksByUser(Long userId);
    List<Task> getTasksByStatus(String status);
}