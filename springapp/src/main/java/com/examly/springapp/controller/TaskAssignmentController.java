package com.examly.springapp.controller;

import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.service.TaskAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {

    @Autowired
    private TaskAssignmentService taskAssignmentService;

    @PostMapping
    public ResponseEntity<TaskAssignment> createAssignment(@RequestBody TaskAssignment assignment) {
        TaskAssignment createdAssignment = taskAssignmentService.createAssignment(assignment);
        return new ResponseEntity<>(createdAssignment, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskAssignment>> getAllAssignments() {
        List<TaskAssignment> assignments = taskAssignmentService.getAllAssignments();
        return new ResponseEntity<>(assignments, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskAssignment> getAssignmentById(@PathVariable Long id) {
        Optional<TaskAssignment> assignment = taskAssignmentService.getAssignmentById(id);
        if (assignment.isPresent()) {
            return new ResponseEntity<>(assignment.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getAssignmentsByUser(@PathVariable Long userId) {
        List<TaskAssignment> assignments = taskAssignmentService.getAssignmentsByUser(userId);
        if (assignments.isEmpty()) {
            return new ResponseEntity<>("No assignments found for user id: " + userId, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(assignments, HttpStatus.OK);
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskAssignment>> getAssignmentsByTask(@PathVariable Long taskId) {
        List<TaskAssignment> assignments = taskAssignmentService.getAssignmentsByTask(taskId);
        return new ResponseEntity<>(assignments, HttpStatus.OK);
    }
}
