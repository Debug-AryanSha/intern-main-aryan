package com.example.taskmanagment.service;

import com.example.taskmanagment.dto.TaskResponseDTO;
import com.example.taskmanagment.entity.Task;
import com.example.taskmanagment.enums.TaskStatus;

import java.util.List;
import java.util.Map;

public interface EmployeeTaskService {
    TaskResponseDTO updateTaskStatus(Long id, TaskStatus status);

    Map<TaskStatus, List<TaskResponseDTO>> fetchTasksOrderByStatus(Long id);

    List<TaskResponseDTO> fetchOverdueTasks(Integer id);

    TaskResponseDTO saveTask(Task task);
}
