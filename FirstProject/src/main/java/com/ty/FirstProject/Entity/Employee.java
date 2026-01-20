package com.ty.FirstProject.Entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


    @Entity
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public class Employee {
        @Column(name = "employee_id")
        @Id

        @GeneratedValue(strategy =
                GenerationType.IDENTITY)
        private long id;
        private String name;
        private String email;
        private String password;
        private double salary;
    }