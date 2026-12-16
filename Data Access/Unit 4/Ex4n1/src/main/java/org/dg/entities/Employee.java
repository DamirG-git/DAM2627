package org.dg.entities;

import jakarta.persistence.*;
import org.dg.utils.ApplicationValidator;

@Entity
@Table(name = "employee")
public class Employee {
    @Id
    @Column(name = "empno", nullable = false)
    private Integer id;

    @Column(name = "ename", length = 10)
    private String ename;

    @Column(name = "job", length = 9)
    private String job;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "deptno")
    private Dept deptno;

    public static ApplicationValidator.ResultValue<Integer> validateId(String empno) {
        return ApplicationValidator.
                basicIntegerVerification(
                        "employee id",
                        empno,
                        null, null,false);
    }

    public static ApplicationValidator.ResultValue<String> validateName(String ename) {
        return ApplicationValidator.
                basicStringVerification(
                        "employee name",
                        ename,
                        null, 10,
                        null, false);
    }

    public static ApplicationValidator.ResultValue<String> validateJob(String job) {
        return ApplicationValidator.
                basicStringVerification(
                        "employee job",
                        job,
                        null, 9,
                        null, true);
    }

    public static ApplicationValidator.ResultValue<Integer> validateDeptNo(String deptno) {
        return ApplicationValidator.
                basicIntegerVerification(
                        "employee department number",
                        deptno,
                        null, null,true);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public Dept getDeptno() {
        return deptno;
    }

    public void setDeptno(Dept deptno) {
        this.deptno = deptno;
    }

}