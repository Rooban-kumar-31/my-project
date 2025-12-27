package com.examly.springapp.controller;

import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.service.TaskAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {
    @Autowired
    private TaskAssignmentService taskAssignmentService;

    @PostMapping
    public ResponseEntity<TaskAssignment> createAssignment(@RequestBody TaskAssignment assignment) {
        TaskAssignment savedAssignment = taskAssignmentService.saveAssignment(assignment);
        return new ResponseEntity<>(savedAssignment, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskAssignment>> getAllAssignments() {
        List<TaskAssignment> assignments = taskAssignmentService.getAllAssignments();
        return new ResponseEntity<>(assignments, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskAssignment> getAssignmentById(@PathVariable Long id) {
        TaskAssignment assignment = taskAssignmentService.getAssignmentById(id);
        return new ResponseEntity<>(assignment, HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<String> getAssignmentsByUserId(@PathVariable Long userId) {
        List<TaskAssignment> assignments = taskAssignmentService.getAssignmentsByUserId(userId);
        if (assignments.isEmpty()) {
            return new ResponseEntity<>("No assignments found for user id: " + userId, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(assignments.toString(), HttpStatus.OK);
    }
}