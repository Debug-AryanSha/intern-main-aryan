package com.example.taskmanagment.service.impl;

import com.example.taskmanagment.dto.NotifyRequestDTO;
import com.example.taskmanagment.dto.TaskResponseDTO;
import com.example.taskmanagment.entity.Task;
import com.example.taskmanagment.enums.TaskPriority;
import com.example.taskmanagment.enums.TaskStatus;
import com.example.taskmanagment.exception.GenericException;
import com.example.taskmanagment.repository.TaskRepository;
import com.example.taskmanagment.service.EmployeeTaskService;
import com.example.taskmanagment.service.NotificationClient;
import com.example.taskmanagment.utility.EmployeeTaskUtility;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeTaskServiceImpl implements EmployeeTaskService {

    private final TaskRepository taskRepository;
    private final EmployeeTaskUtility employeeTaskUtility;
    private final NotificationClient notificationClient;

    @Override
    public TaskResponseDTO saveTask(Task task) {
        Task savedTask = taskRepository.save(task);
        if (TaskPriority.CRITICAL.equals(task.getTaskPriority())) {
            NotifyRequestDTO request = NotifyRequestDTO.builder()
                    .receiverUserId(savedTask.getEmployeeId())
                    .message(savedTask.getDescription())
                    .build();
            notificationClient.notifySms(request);
        }
        return employeeTaskUtility.convertTaskToResponseDto(savedTask);
    }

    @Override
    public TaskResponseDTO updateTaskStatus(Long id, TaskStatus status) {
        Task exisitingTask = taskRepository.findById(id).orElseThrow(
                () -> new GenericException("Could not find Task by given Id: " + id)
        );

        employeeTaskUtility.isValidUpdateStatus(exisitingTask, status);

        exisitingTask.setStatus(status);
        Task updatedTask = taskRepository.save(exisitingTask);
        if (TaskStatus.DONE.equals(updatedTask.getStatus())) {
            NotifyRequestDTO request = NotifyRequestDTO.builder()
                    .receiverUserId(updatedTask.getEmployeeId())
                    .title(updatedTask.getTitle())
                    .message(updatedTask.getDescription())
                    .build();
            notificationClient.notifyPush(request);
        }
        return employeeTaskUtility.convertTaskToResponseDto(updatedTask);
    }

    @Override
    public Map<TaskStatus, List<TaskResponseDTO>> fetchTasksOrderByStatus(Long employeeId) {
        // fetch all the tasks for an employee Id and then stream and group them by status and return.
        return taskRepository.fetchAllTasksByEmployeeId(employeeId)
                .stream()
                .map(employeeTaskUtility::convertTaskToResponseDto)
                .collect(Collectors.groupingBy(TaskResponseDTO::getStatus));
    }

    @Override
    public List<TaskResponseDTO> fetchOverdueTasks(Integer id) {
        // get all the tasks from the table where the employee is from the particular department ID and the tasks are in OVERDUE status.
        return taskRepository.findAllOverdueTasksByDepartmentId(id)
                .stream()
                .map(employeeTaskUtility::convertTaskToResponseDto)
                .sorted(Comparator.comparing(TaskResponseDTO::getTaskPriority)
                        .thenComparing(TaskResponseDTO::getAssignedAt).reversed())
                .toList();
    }
}
