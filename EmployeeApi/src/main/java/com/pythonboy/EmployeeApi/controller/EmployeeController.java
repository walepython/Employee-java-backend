package com.pythonboy.EmployeeApi.controller;

import com.pythonboy.EmployeeApi.dto.EmployeeDto;
import com.pythonboy.EmployeeApi.model.Employee;
import com.pythonboy.EmployeeApi.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/")
@Tag(name="Employee Management Apis")
//@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173", "https://employee-java-frontend.vercel.app"})
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Operation(
            summary = "Create New Employee",
            description = "Create New Employee With All Their Informations"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Http Status 201 Created"
    )

    // CORS ( Cross Origin Request Sharing)
    //@CrossOrigin(origin = "http://localhost:3000")

    @PostMapping("newemployee")
    public ResponseEntity<Employee> newEmployee(@RequestBody EmployeeDto employeeDto){
        return employeeService.newEmployee(employeeDto);
    }

    @Operation(
            summary = "Getting an Employee",
            description = "This is to get a particular employee via id"
    )
    @ApiResponse(
            responseCode = "302",
            description = "Http Status 302 Found"
    )
    // @CrossOrigin(origin = "*")
    //@CrossOrigin(origin = "http://localhost:3000")

    @GetMapping("employee/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN','USER')")
    public ResponseEntity<?>getEmployee(@PathVariable int id){

        return employeeService.getEmployee(id);
    }

    @GetMapping("allemployees")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?>getEmployees(){

        return employeeService.getEmployees();
    }


    @PostMapping("updateemployee/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN','USER')")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable int id,
            @RequestBody EmployeeDto employeeDto){

        return employeeService.updateEmployee(id,employeeDto);
    }

    @GetMapping("employees/{departId}")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public List<Employee> getEmployeeByDepart(
            @PathVariable int departId){

        return employeeService.getEmployeeByDepartId(departId);
    }

    @DeleteMapping("deleteemployee/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public void deleteEmployee(@PathVariable int id){
        employeeService.deleteEmployee(id);
    }
}
