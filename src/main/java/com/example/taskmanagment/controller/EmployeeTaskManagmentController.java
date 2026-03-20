package com.example.taskmanagment.controller;

import com.example.taskmanagment.dto.TaskRequestDTO;
import com.example.taskmanagment.dto.TaskResponseDTO;
import com.example.taskmanagment.enums.TaskStatus;
import com.example.taskmanagment.service.EmployeeTaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

import static com.example.taskmanagment.utility.EmployeeTaskUtility.convertRequestDtoToEntity;

@RequiredArgsConstructor
@RestController
@RequestMapping("/employee")
public class EmployeeTaskManagmentController {

    private final EmployeeTaskService employeeTaskService;

    @PostMapping("/tasks/create")
    public ResponseEntity<TaskResponseDTO> createNewTask(@RequestBody TaskRequestDTO taskRequestDto) {
        TaskResponseDTO taskResponseDTO = employeeTaskService.saveTask(convertRequestDtoToEntity(taskRequestDto));
        return ResponseEntity.ok(taskResponseDTO);
    }

    @PatchMapping("/tasks/{id}/{status}")
    public ResponseEntity<TaskResponseDTO> updateStatus(@PathVariable Long id, @PathVariable TaskStatus status) {
        TaskResponseDTO taskResponseDTO = employeeTaskService.updateTaskStatus(id, status);
        return ResponseEntity.ok(taskResponseDTO);
    }

    @GetMapping("/employees/{id}/tasks")
    public ResponseEntity<Map<TaskStatus, List<TaskResponseDTO>>> getTasks(@PathVariable Long id) {
        Map<TaskStatus, List<TaskResponseDTO>> taskResponseDTO = employeeTaskService.fetchTasksOrderByStatus(id);
        return ResponseEntity.ok(taskResponseDTO);
    }

    @GetMapping("/departments/{id}/tasks/overdue")
    public ResponseEntity<List<TaskResponseDTO>> getOverdueTasks(@PathVariable Integer id) {
        List<TaskResponseDTO> taskResponseDTO = employeeTaskService.fetchOverdueTasks(id);
        return ResponseEntity.ok(taskResponseDTO);
    }
}
