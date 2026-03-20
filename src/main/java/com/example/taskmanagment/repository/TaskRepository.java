package com.example.taskmanagment.repository;

import com.example.taskmanagment.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    @Query(value = """
            SELECT * FROM employee_task WHERE employee_id = :employeeId
            """, nativeQuery = true)
    List<Task> fetchAllTasksByEmployeeId(Long employeeId);

    @Query(value = """
            SELECT task.* from employee_task task 
                join employee e
                join department d 
            on task.employee_id = e.id and e.department_id = d.department_id
            where d.department_id = :departmentId
            and task.status = OVERDUE
            """, nativeQuery = true)
    List<Task> findAllOverdueTasksByDepartmentId(Integer departmentId);
}
