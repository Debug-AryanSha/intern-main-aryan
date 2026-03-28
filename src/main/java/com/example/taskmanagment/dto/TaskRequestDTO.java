package com.example.taskmanagment.dto;

import com.example.taskmanagment.enums.TaskPriority;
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
public class TaskRequestDTO {
    String title;
    String description;
    TaskPriority taskPriority;
    LocalDate dueDate;
    LocalDateTime assignedAt;
    Long employeeId;
}
