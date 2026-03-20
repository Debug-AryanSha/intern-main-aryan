package com.example.taskmanagment.utility;

import com.example.taskmanagment.dto.TaskRequestDTO;
import com.example.taskmanagment.dto.TaskResponseDTO;
import com.example.taskmanagment.entity.Task;
import com.example.taskmanagment.enums.TaskStatus;
import com.example.taskmanagment.exception.GenericException;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class EmployeeTaskUtility {

    public void isValidUpdateStatus(Task existingTask, TaskStatus updateStatus) {
        if (existingTask.getStatus() == TaskStatus.DONE)
            throw new GenericException("Cannot update task in current status: " + existingTask.getStatus());
        if (existingTask.getStatus() == updateStatus)
            throw new GenericException("Task has already been updated with given status");
    }

    public TaskResponseDTO convertTaskToResponseDto(Task updatedTask) {
        return TaskResponseDTO.builder()
                .id(updatedTask.getId())
                .title(updatedTask.getTitle())
                .description(updatedTask.getDescription())
                .taskPriority(updatedTask.getTaskPriority())
                .status(updatedTask.getStatus())
                .dueDate(updatedTask.getDueDate())
                .assignedAt(updatedTask.getAssignedAt())
                .build();
    }

    public static Task convertRequestDtoToEntity(TaskRequestDTO newTask) {
        return Task.builder()
                .title(newTask.getTitle())
                .description(newTask.getDescription())
                .taskPriority(newTask.getTaskPriority())
                .status(TaskStatus.TODO)
                .dueDate(newTask.getDueDate())
                .assignedAt(LocalDateTime.now())
                .employeeId(newTask.getEmployeeId())
                .build();
    }
}
