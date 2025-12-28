package com.examly.springapp.service;

import com.examly.springapp.model.TaskAssignment;
import java.util.List;
import java.util.Optional;

public interface TaskAssignmentService {
    TaskAssignment createAssignment(TaskAssignment assignment);
    List<TaskAssignment> getAllAssignments();
    Optional<TaskAssignment> getAssignmentById(Long id);
    List<TaskAssignment> getAssignmentsByUser(Long userId);
    List<TaskAssignment> getAssignmentsByTask(Long taskId);
}
