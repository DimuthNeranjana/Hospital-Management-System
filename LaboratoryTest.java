package com.smartcare.smartcare.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "laboratory_test")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LaboratoryTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "lab_test_id")
    private Integer labTestId;

    @Column(name = "test_name", nullable = false, length = 100)
    private String testName;

    @Column(name = "test_date", nullable = false)
    private LocalDate testDate;

    @Column(name = "test_result", length = 255)
    private String testResult;

    @Column(name = "technician_name", nullable = false, length = 100)
    private String technicianName;

    @Column(name = "test_status", nullable = false)
    private TestStatus testStatus = TestStatus.PENDING;

    @JsonIgnore
    @ManyToMany(mappedBy = "labTests")
    private List<Doctor> doctors;
}
