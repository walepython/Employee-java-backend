package com.pythonboy.EmployeeApi.repository;

import com.pythonboy.EmployeeApi.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepo extends JpaRepository<Department,Integer> {

}
