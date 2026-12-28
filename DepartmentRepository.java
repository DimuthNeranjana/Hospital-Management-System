package com.smartcare.smartcare.repository;

import com.smartcare.smartcare.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
    Optional<Department> findByDeptNameIgnoreCase(String deptName);
}
