package com.example.taskmanagment.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    Long id;
    String name;
    String email;
    String designation;

    @Column(name = "joining_date")
    LocalDate joiningDate;

    @Column(name ="department_id")
    Integer departmentId;

//    @ManyToOne
//    @JoinColumn(name = "department_id")
//    Department department;
}
