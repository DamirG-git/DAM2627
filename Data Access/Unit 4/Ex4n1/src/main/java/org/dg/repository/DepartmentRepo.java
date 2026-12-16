package org.dg.repository;

import org.dg.database.Connection;
import org.dg.entities.Dept;
import org.hibernate.Transaction;
import org.dg.utils.ApplicationLogger;

import java.util.List;
import java.util.Objects;

public class DepartmentRepo {


    private final Connection connection;
    private final ApplicationLogger logger;

    public DepartmentRepo(ApplicationLogger logger, Connection con) {
        connection = con;
        this.logger = logger;
    }

    public DepartmentRepo() {
        connection = Connection.getInstance();
        logger = ApplicationLogger.getInstance();
    }

    public void add(Dept dept) {
        Transaction transaction = null;
        try (var session = connection.getSession()) {
            logger.log("Adding new department:  " + dept, ApplicationLogger.LogLevel.DEBUG);
            transaction = session.beginTransaction();
            session.persist(dept);
            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw ex;
        }
    }

    public void delete(int deptId) {
        Transaction transaction = null;
        try (var session = connection.getSession()) {
            transaction = session.beginTransaction();
            logger.log("Searching for department with id: " + deptId, ApplicationLogger.LogLevel.DEBUG);
            var dept = session.find(Dept.class, deptId);
            if (dept != null) {
                session.remove(dept);
            } else {
                logger.log("No department find with id: " + deptId, ApplicationLogger.LogLevel.DEBUG);
                transaction.rollback();
                return;
            }
            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw ex;
        }
    }

    public Dept update(Dept input) {
        try (var session = connection.getSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                logger.log("Searching for department with id: " + input.getId(),
                        ApplicationLogger.LogLevel.DEBUG
                );
                var dept = session.find(Dept.class, input.getId());
                if (dept == null) {
                    logger.log(
                            "Department not found with id: " + input.getId(),
                            ApplicationLogger.LogLevel.DEBUG
                    );
                    transaction.rollback();
                    return dept;
                }
                logger.log("Updating department: " + dept,
                        ApplicationLogger.LogLevel.DEBUG
                );

                updateChangedFields(input, dept);
                transaction.commit();
                return dept;
            } catch (Exception ex) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                throw ex;
            }
        }
    }

    public Dept findById(int employeeId) {
        try (var session = connection.getSession()) {
            logger.log("Searching for department with id: " + employeeId, ApplicationLogger.LogLevel.DEBUG);
            var dept = session.find(Dept.class, employeeId);
            if (dept != null) {
                logger.log("Department found with id: " + employeeId, ApplicationLogger.LogLevel.DEBUG);
                return dept;
            }
        }
        return null;
    }

    private void updateChangedFields(Dept input, Dept db) {
        if (input.getDname() != null && !input.getDname().equals(db.getDname())) {
            db.setDname(input.getDname());
        }
        if (!Objects.equals(input.getLoc(), db.getLoc())) {
            db.setLoc(input.getLoc());
        }
    }

    public List<Dept> findAll() {
        try (var session = connection.getSession()) {
            return session.createQuery("from Dept", Dept.class).list();
        }
    }
}
