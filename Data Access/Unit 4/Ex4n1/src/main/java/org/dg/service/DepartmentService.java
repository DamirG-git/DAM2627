package org.dg.service;

import org.dg.entities.Dept;
import org.dg.repository.DepartmentRepo;
import org.dg.utils.ApplicationLogger;

import java.util.List;

public class DepartmentService {


    private final DepartmentRepo departmentRepo;
    private final ApplicationLogger logger;

    public DepartmentService(ApplicationLogger logger, DepartmentRepo departmentRepo) {
        this.departmentRepo = departmentRepo;
        this.logger = logger;
    }

    public DepartmentService(ApplicationLogger logger) {
        this.departmentRepo = new DepartmentRepo();
        this.logger = logger;
    }

    public Dept findById(int id) {
        return this.departmentRepo.findById(id);
    }

    public List<Dept> findAll() {
        return this.departmentRepo.findAll();
    }

    public void addDepartment(Dept dept) {
        this.departmentRepo.add(dept);
    }

    public void delete(Integer id) {
        this.departmentRepo.delete(id);
    }

    public Dept updateDepartment(Dept department) {
        return departmentRepo.update(department);
    }
}
