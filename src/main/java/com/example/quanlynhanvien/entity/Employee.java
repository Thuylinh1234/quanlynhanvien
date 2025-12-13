package com.example.quanlynhanvien.entity;

import com.example.quanlynhanvien.exception.Gender;

import lombok.*;
import lombok.experimental.FieldDefaults;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "employee")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Employee {

    @Id
    @Column(columnDefinition = "char(36)")
    String id;

    @Column(columnDefinition = "varchar(255)")
    String name;

    @Column(name = "dob")
    LocalDate dob;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender",
            columnDefinition = "enum('MALE', 'FEMALE', 'OTHER')")
    Gender gender;

    @Column(name = "salary", columnDefinition = "decimal(15,2)")
    double salary;

    @Column(name = "phone", columnDefinition = "varchar(15)")
            String phone;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
            Department department;
}