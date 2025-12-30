package com.employee.employeeapi.Controller;

import com.employee.employeeapi.Entity.Employee;
import com.employee.employeeapi.Service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employee/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        return employeeService.getEmployee(id);
    }

    @GetMapping("/employees")
    public List<Employee> getEmployees() {
        return employeeService.getAllEmployees();
    }

    @PutMapping("/employee")
    public String updateEmployee(@RequestBody Employee ref) {
        Employee opt = employeeService.getEmployee(ref.getId());
        if (opt == null) {
            return "Employee not found";
        } else {
            opt.setName(ref.getName());
            opt.setEmail(ref.getEmail());
            opt.setSalary(ref.getSalary());
            employeeService.createEmployee(opt);
            return "Employee updated successfully";
        }
    }

    @DeleteMapping("/employee/{id}")
    public String deleteEmployee(@PathVariable int id) {
        Employee opt = employeeService.getEmployee(id);
        if (opt == null) {
            return "Employee not found";
        } else {
            employeeService.deleteEmployee(opt);
            return "Employee deleted successfully";
        }
    }

    @PostMapping("/employee")
    public String createEmployee(@RequestBody Employee ref) {
        employeeService.createEmployee(ref);
        return "Employee created successfully";
    }


}
