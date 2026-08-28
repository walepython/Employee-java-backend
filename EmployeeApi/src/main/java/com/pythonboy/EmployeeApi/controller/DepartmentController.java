package com.pythonboy.EmployeeApi.controller;

import com.pythonboy.EmployeeApi.model.Department;
import com.pythonboy.EmployeeApi.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping("newdepartment")
    @PreAuthorize("hasAuthority('ADMIN')")
    public Department department(@RequestBody Department department){
        return departmentService.newDepartment(department);
    }

    @GetMapping("departments")
    // ✅ CORRECT: Use hasAnyAuthority for multiple roles
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public List<Department> getDepartment(){
        return departmentService.allDepartments();
    }

    @GetMapping("getdepartment/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public Department getdepartment(@PathVariable int id){
        return departmentService.getdepartment(id);
    }

    @PostMapping("updatedepartment/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<Department> updadatedepartment(@PathVariable int id, @RequestBody Department department){
        return departmentService.updatedepartment(id,department);
    }

    @DeleteMapping("deletedepartment/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<String> deleteDepartment(@PathVariable int id){
        return departmentService.deleteDepartment(id);
    }

}