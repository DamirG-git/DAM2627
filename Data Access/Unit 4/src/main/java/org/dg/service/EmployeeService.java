package org.dg.service;

import org.dg.entities.Employee;
import org.dg.repository.EmployeeRepo;
import org.dg.utils.ApplicationLogger;

import java.util.List;

public class EmployeeService {

    private final EmployeeRepo employeeRepo;
    private final ApplicationLogger logger;

    public EmployeeService(ApplicationLogger logger, EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
        this.logger = logger;
    }

    public EmployeeService(ApplicationLogger logger) {
        this.employeeRepo = new EmployeeRepo();
        this.logger = logger;
    }

    public Employee findById(Integer id) {
        return employeeRepo.findById(id);
    }

    public List<Employee> findAllByDeptId(Integer deptId) {
        return employeeRepo.findAllByDeptId(deptId);
    }

    public void delete(Integer id) {
        employeeRepo.delete(id);
    }

    public void addEmployee(Employee employee) {
        employeeRepo.add(employee);
    }

    public Employee updateEmployee(Employee employee) {
        return employeeRepo.update(employee);
    }

    public List<Employee> findAll() {
        return employeeRepo.findAll();
    }
}
