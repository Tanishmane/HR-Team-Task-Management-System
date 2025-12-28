package com.examly.springapp.service;

import com.examly.springapp.model.TaskStatusLog;
import java.util.List;
import java.util.Optional;

public interface TaskStatusLogService {
    TaskStatusLog createStatusLog(TaskStatusLog statusLog);
    List<TaskStatusLog> getAllStatusLogs();
    Optional<TaskStatusLog> getStatusLogById(Long id);
    List<TaskStatusLog> getStatusLogsByTask(Long taskId);
    List<TaskStatusLog> getStatusLogsByOldStatus(String oldStatus);
}
