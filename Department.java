package com.smartcare.smartcare.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "department")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dept_id")
    private Integer deptId;

    @Column(name = "dept_name", nullable = false, length = 50)
    private String deptName;

    @Column(name = "location", nullable = false, length = 100)
    private String location;

    @Column(name = "head_doctor", nullable = false, length = 100)
    private String headDoctor;

    @JsonIgnore
    @OneToMany(mappedBy = "department")
    private List<Doctor> doctors;
}

