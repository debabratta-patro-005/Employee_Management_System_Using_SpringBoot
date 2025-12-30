package com.employee.employeeapi.Service;

import com.employee.employeeapi.Entity.Employee;
import com.employee.employeeapi.Repository.EmployeeRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {


    private final EmployeeRepo employeerepo;

    public EmployeeService(EmployeeRepo employeerepo) {
        this.employeerepo = employeerepo;
    }

    public List<Employee> getAllEmployees() {
        return employeerepo.findAll();
    }
    public Employee getEmployee(int id) {
        return employeerepo.findById(id).orElse(null);
    }

    public void createEmployee(Employee ref) {
        employeerepo.save(ref);
    }

    public void deleteEmployee(Employee ref) {
        employeerepo.delete(ref);
    }
}
