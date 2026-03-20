package com.example.taskmanagment.dto;

import com.example.taskmanagment.enums.TaskPriority;
import com.example.taskmanagment.enums.TaskStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TaskResponseDTO {
    Long id;
    String title;
    String description;
    TaskPriority taskPriority;
    TaskStatus status;
    LocalDate dueDate;
    LocalDateTime assignedAt;
}
