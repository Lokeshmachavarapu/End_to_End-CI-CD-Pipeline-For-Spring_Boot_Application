package com.lokesh.employeeapp.service;

import com.lokesh.employeeapp.model.Employee;
import com.lokesh.employeeapp.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    public Employee saveEmployee(Employee emp) {
        return repo.save(emp);
    }

    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    public void deleteEmployee(Long id) {
        repo.deleteById(id);
    }
}
