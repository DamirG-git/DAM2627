package org.dg.repository;

import org.dg.database.Connection;
import org.dg.entities.Employee;
import org.hibernate.Transaction;
import org.dg.utils.ApplicationLogger;

import java.util.List;
import java.util.Objects;

public class EmployeeRepo {

    private final Connection connection;
    private final ApplicationLogger logger;

    public EmployeeRepo(ApplicationLogger logger, Connection con) {
        connection = con;
        this.logger = logger;
    }

    public EmployeeRepo() {
        connection = Connection.getInstance();
        logger = ApplicationLogger.getInstance();
    }

    public void add(Employee e) {
        Transaction transaction = null;
        try (var session = connection.getSession()) {
            transaction = session.beginTransaction();
            try {
                session.persist(e);
                transaction.commit();
            } catch (Exception ex) {
                if (transaction != null && transaction.isActive()) {
                    transaction.rollback();
                }
                logger.log(ex.getMessage(), ApplicationLogger.LogLevel.DEBUG);
            }
        }
    }

    public void delete(int employeeId) {
        Transaction transaction = null;
        try (var session = connection.getSession()) {
            transaction = session.beginTransaction();
            try {
                var employee = session.find(Employee.class, employeeId);
                if (employee != null) {
                    session.remove(employee);
                } else {
                    logger.log("No employee find with id: " + employeeId, ApplicationLogger.LogLevel.DEBUG);
                    transaction.rollback();
                    return;
                }
                transaction.commit();
            } catch (Exception ex) {
                if (transaction != null && transaction.isActive()) {
                    transaction.rollback();
                }
                logger.log(ex.getMessage(), ApplicationLogger.LogLevel.ERROR);
            }
        }
    }

    public Employee update(Employee input) {
        Transaction transaction = null;
        Employee employee = null;
        try (var session = connection.getSession()) {
            transaction = session.beginTransaction();
            try {
                employee = session.find(Employee.class, input.getId());
                if (employee != null) {
                    updateChangedFields(input, employee);
                } else {
                    logger.log("No employee found with id: " + input.getId(), ApplicationLogger.LogLevel.DEBUG);
                    transaction.rollback();
                    return employee;
                }
                transaction.commit();
            } catch (Exception ex) {
                if (transaction != null && transaction.isActive()) {
                    transaction.rollback();
                    employee = null;
                }
                logger.log(ex.getMessage(), ApplicationLogger.LogLevel.DEBUG);
            }
        }
        return employee;
    }

    public Employee findById(int employeeId) {
        try (var session = connection.getSession()) {
            var employee = session.createQuery("Select e from Employee e JOIN fetch e.deptno where e.id = :id", Employee.class).setParameter("id", employeeId).uniqueResultOptional();
            if (employee.isPresent()) {
                logger.log("Employee found with id: " + employeeId, ApplicationLogger.LogLevel.DEBUG);
                return employee.orElse(null);
            }
        }
        return null;
    }

    public List<Employee> findAllByDeptId(int deptId) {
        try (var session = connection.getSession()) {
            return session.createQuery(
                            "SELECT e FROM Employee e WHERE e.deptno.id = :deptId",
                            Employee.class
                    ).setParameter("deptId", deptId)
                    .getResultList();
        }
    }

    private void updateChangedFields(Employee input, Employee db) {
        if (input.getDeptno() != null && !input.getDeptno().equals(db.getDeptno())) {
            db.setDeptno(input.getDeptno());
        }
        if (input.getEname() != null && !input.getEname().equals(db.getEname())) {
            db.setEname(input.getEname());
        }
        if (!Objects.equals(input.getJob(), db.getJob())) {
            db.setJob(input.getJob());
        }


    }

    public List<Employee> findAll() {
        try (var session = connection.getSession()) {
            return session.createQuery("FROM Employee e", Employee.class).getResultList();
        }
    }
}
