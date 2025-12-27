package com.examly.springapp.service;

import com.examly.springapp.model.Department;
import org.springframework.data.domain.Page;
import java.util.List;

public interface DepartmentService {
    List<Department> getAllDepartments();
    Department getDepartmentById(String id);
    Department saveDepartment(Department department);
    Department updateDepartment(String id, Department department);
    void deleteDepartment(String id);
    Page<Department> getDepartmentsPaginated(int pageNumber, int pageSize);
}