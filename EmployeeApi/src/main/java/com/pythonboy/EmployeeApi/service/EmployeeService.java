package com.pythonboy.EmployeeApi.service;

import com.pythonboy.EmployeeApi.dto.EmailDetails;
import com.pythonboy.EmployeeApi.dto.EmployeeDto;
import com.pythonboy.EmployeeApi.dto.EmployeeInfo;
import com.pythonboy.EmployeeApi.model.Department;
import com.pythonboy.EmployeeApi.model.Employee;
import com.pythonboy.EmployeeApi.repository.DepartmentRepo;
import com.pythonboy.EmployeeApi.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private DepartmentRepo departmentRepo;

    @Autowired
    private EmailService emailService;

    public ResponseEntity<Employee> newEmployee(EmployeeDto employeeDto) {
         double salary = 0;
         double tax = 0;
         double balance = 0;

         Employee employee = new Employee();
         employee.setFirstName(employeeDto.getFirstName());
         employee.setLastName(employeeDto.getLastName());
         employee.setAge(employeeDto.getAge());
         employee.setEmail(employeeDto.getEmail());
         employee.setDepartId(employeeDto.getDepartId());

         int yearOfExperience = employeeDto.getYearOfExperience();
         if(yearOfExperience < 3){
             salary = 5000;
             tax = 0.1;

         } else if (yearOfExperience<5) {
             salary = 8000;
             tax = 0.15;
         }
         else if (yearOfExperience<8) {
             salary = 15000;
             tax = 0.20;
         }
         else if (yearOfExperience<10) {
             salary = 20000;
             tax = 0.25;
         }
         else{
             salary = 30000;
             tax = 0.30;
         }
         balance = salary-(tax*salary);

         employee.setYearOfExperience(yearOfExperience);
         employee.setSalary(salary);
         employee.setTax(tax);
         employee.setBalance(balance);
        System.out.println("Year = " + employeeDto.getYearOfExperience());
        System.out.println("Employee year = " + employee.getYearOfExperience());

         employee = employeeRepo.save(employee);
         Department department = departmentRepo.findById(employeeDto.getDepartId()).get();
         department.setNumberOfStaff(department.getNumberOfStaff()+1);
         departmentRepo.save(department);

        try {
            EmailDetails emailDetails = new EmailDetails();
            emailDetails.setRecipient(employee.getEmail());
            emailDetails.setSubject("EMPLOYEE CREATION");
            emailDetails.setMessageBody("Welcome To Walepython coding company" + "\n"
                    + "Employee Name:" + employee.getFirstName() + "\n"
                    + "Your Staff ID:" + "soft" + 2026 + employee.getId() + "\n"
                    + "Your Salary:" + employee.getSalary() + "\n");
            emailService.sendMail(emailDetails);
        } catch (Exception e) {
            System.out.println("⚠️ Email failed to send, continuing anyway: " + e.getMessage());
        }

        return new ResponseEntity<>(employee, HttpStatus.CREATED);
    }



     public ResponseEntity<?> getEmployee(int id) {
        if(employeeRepo.existsById(id)){
            EmployeeInfo employeeInfo = new EmployeeInfo(); // tightly coupled

            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String currentUsername = auth.getName();

            Employee employee = employeeRepo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Employee not found"));

            boolean isAdmin = auth.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ADMIN"));

            // ✅ If USER, only allow access to their own record
            if (!isAdmin && !employee.getEmail().equalsIgnoreCase(currentUsername)) {
                return new ResponseEntity<>(HttpStatus.FORBIDDEN);
            }

            Department department = departmentRepo.findById(employee.getDepartId()).get();

            employeeInfo.setEmployee(employee);
            employeeInfo.setDepartment(department);

            return new ResponseEntity<>(employeeInfo,HttpStatus.OK);
        }
        else {
            EmployeeInfo employeeInfo = new EmployeeInfo();
            return new ResponseEntity<>(employeeInfo,HttpStatus.NOT_FOUND);
        }

    }

    public ResponseEntity<List<Employee>> getEmployees() {
        List<Employee> employees = employeeRepo.findAll();

        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    public ResponseEntity<Employee> updateEmployee(int id, EmployeeDto employeeDTO) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = auth.getName();

        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // ✅ Check role
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ADMIN"));

        // ✅ If USER, only allow update of their own record
        if (!isAdmin && !employee.getEmail().equalsIgnoreCase(currentUsername)) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        double salary = 0;
        double tax = 0;
        double balance =0;
        employee.setFirstName(employeeDTO.getFirstName());
        employee.setLastName(employeeDTO.getLastName());
        employee.setAge(employeeDTO.getAge());
        employee.setEmail(employeeDTO.getEmail());
        employee.setYearOfExperience((employeeDTO.getYearOfExperience()));

        if(employee.getDepartId() == employeeDTO.getDepartId())
        {
            employee.setDepartId(employeeDTO.getDepartId());
        }
        else{
            Department department_of_employee = departmentRepo.findById(employee.getDepartId()).get();
            department_of_employee.setNumberOfStaff(department_of_employee.getNumberOfStaff()-1);
            departmentRepo.save(department_of_employee);
            Department update_department = departmentRepo.findById(employeeDTO.getDepartId()).get();
            update_department.setNumberOfStaff(update_department.getNumberOfStaff()+1);
            departmentRepo.save(update_department);
        }
        int yoe = employeeDTO.getYearOfExperience();
        if(yoe <3)
        {
            salary =5000;
            tax =0.1;
        }
        else if (yoe<5)
        {
            salary = 8000;
            tax =0.15;
        }
        else
        if (yoe<8)
        {
            salary = 15000;
            tax = 0.20;
        }
        else if (yoe <10)
        {
            salary = 20000;
            tax =0.15;
        }
        else {
            salary = 30000;
            tax =0.15;

        }
        balance = salary -(tax*salary);
        employee.setYearOfExperience(yoe);
        employee.setSalary(salary);
        employee.setTax(tax);
        employee.setBalance(balance);

        employee.setDepartId(employeeDTO.getDepartId());

        employee = employeeRepo.save(employee);
        return new ResponseEntity<>(employee, HttpStatus.CREATED);}

    public List<Employee> getEmployeeByDepartId(int departId) {
        Department depart = departmentRepo.findById(departId).get();
        List<Employee> employees = employeeRepo.findAll();
        List<Employee> empDepart = new ArrayList<>();
        for(Employee emp : employees){
            if(emp.getDepartId()==departId)
            {
                empDepart.add(emp);
            }
        }
        return empDepart;}


    public ResponseEntity<Void> deleteEmployee(int id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ADMIN"));

        if (!isAdmin) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        if (!employeeRepo.existsById(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Employee employee = employeeRepo.findById(id).get();

        // keep the department's staff count in sync, same pattern used elsewhere
        departmentRepo.findById(employee.getDepartId()).ifPresent(dept -> {
            dept.setNumberOfStaff(Math.max(0, dept.getNumberOfStaff() - 1));
            departmentRepo.save(dept);
        });

        employeeRepo.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
