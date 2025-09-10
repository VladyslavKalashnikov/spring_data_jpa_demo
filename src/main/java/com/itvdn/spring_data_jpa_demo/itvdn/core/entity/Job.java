package com.itvdn.spring_data_jpa_demo.itvdn.core.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Set;

@Data
@Entity
@Table(name = "job")
@NoArgsConstructor
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "company_name", nullable = false)
    @Enumerated(EnumType.STRING)
    private Company company;

    @Column(name = "experience")
    private Double experience;

    @Column(name = "title", nullable = false, length = 500)
    private String title;

    @Column(name = "max_salary")
    private Integer maxSalary;

    @Column(name = "min_salary")
    private Integer minSalary;

    @OneToMany(mappedBy = "job")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<JobHistory> jobHistories;
}