package com.smartcare.smartcare.service;

import com.smartcare.smartcare.entity.Department;
import com.smartcare.smartcare.exception.ResourceNotFoundException;
import com.smartcare.smartcare.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Integer id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
    }

    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }

    public Department updateDepartment(Integer id, Department updated) {
        Department existing = getDepartmentById(id);
        existing.setDeptName(updated.getDeptName());
        existing.setLocation(updated.getLocation());
        existing.setHeadDoctor(updated.getHeadDoctor());
        return departmentRepository.save(existing);
    }

    public void deleteDepartment(Integer id) {
        Department existing = getDepartmentById(id);
        departmentRepository.delete(existing);
    }
}
