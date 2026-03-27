package com.taskmanager.task.project.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users") // optional but recommended
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "emply_name", nullable = false)
    private String employee_name;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;
}