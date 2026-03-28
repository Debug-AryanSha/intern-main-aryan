package com.example.taskmanagment.entity;

import com.example.taskmanagment.enums.TaskPriority;
import com.example.taskmanagment.enums.TaskStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "employee_task")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String title;
    String description;

    @Column(name = "task_priority")
    @Enumerated(EnumType.STRING)
    TaskPriority taskPriority;

    @Enumerated(EnumType.STRING)
    TaskStatus status;
    LocalDate dueDate;

    @Column(name = "assigned_at")
    LocalDateTime assignedAt;

    @Column(name = "employee_id")
    Long employeeId;

//    @ManyToOne
//    @JoinColumn(name = "employee_id")
//    Employee employee;
}
