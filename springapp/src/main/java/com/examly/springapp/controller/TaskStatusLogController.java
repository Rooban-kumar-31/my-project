package com.examly.springapp.controller;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.service.TaskStatusLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {
    @Autowired
    private TaskStatusLogService taskStatusLogService;

    @PostMapping
    public ResponseEntity<TaskStatusLog> createStatusLog(@RequestBody TaskStatusLog statusLog) {
        TaskStatusLog savedLog = taskStatusLogService.saveStatusLog(statusLog);
        return new ResponseEntity<>(savedLog, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getAllStatusLogs() {
        List<TaskStatusLog> logs = taskStatusLogService.getAllStatusLogs();
        return new ResponseEntity<>(logs, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusLog> getStatusLogById(@PathVariable Long id) {
        TaskStatusLog log = taskStatusLogService.getStatusLogById(id);
        return new ResponseEntity<>(log, HttpStatus.OK);
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskStatusLog>> getLogsByTask(@PathVariable Long taskId) {
        List<TaskStatusLog> logs = taskStatusLogService.getLogsByTask(taskId);
        return new ResponseEntity<>(logs, HttpStatus.OK);
    }

    @GetMapping("/old/{oldStatus}")
    public ResponseEntity<String> getLogsByOldStatus(@PathVariable String oldStatus) {
        List<TaskStatusLog> logs = taskStatusLogService.getLogsByOldStatus(oldStatus);
        if (logs.isEmpty()) {
            return new ResponseEntity<>("No logs found with oldStatus: " + oldStatus, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(logs.toString(), HttpStatus.OK);
    }
}