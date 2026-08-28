package com.pythonboy.EmployeeApi.service;

import com.pythonboy.EmployeeApi.model.Department;
import com.pythonboy.EmployeeApi.repository.DepartmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepo departmentRepo;

    public Department newDepartment(Department department) {
        return departmentRepo.save(department);
    }

    public List<Department> allDepartments( ) {
        return departmentRepo.findAll();
    }

    public Department getdepartment(int id) {
        return departmentRepo.findById(id).get();
    }
    public ResponseEntity<Department> updatedepartment(int id, Department department){
        if (departmentRepo.existsById(id)) {
            Department department1 = departmentRepo.findById(id).get();
            department1.setName(department.getName());
            department1.setNumberOfStaff(department.getNumberOfStaff());
            department1.setHeadOfDepartment(department.getHeadOfDepartment());
            Department updated = departmentRepo.save(department1);
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    public ResponseEntity<String> deleteDepartment(int id) {
        try {
            if (!departmentRepo.existsById(id)) {
                return new ResponseEntity<>("Department not found", HttpStatus.NOT_FOUND);
            }
            departmentRepo.deleteById(id);
            return new ResponseEntity<>("Department deleted successfully", HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("🔴 Error deleting department: " + e.getMessage());
            return new ResponseEntity<>("Error deleting department", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
