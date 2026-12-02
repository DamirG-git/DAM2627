package org.dg.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.dg.utils.ApplicationValidator;

@Entity
@Table(name = "dept")
public class Dept {
    @Id
    @Column(name = "deptno", nullable = false)
    private Integer id;

    public static ApplicationValidator.ResultValue<Integer> validateId(String deptno) {
        return ApplicationValidator.
                basicIntegerVerification(
                        "department number",
                        deptno,
                        null, null,false);
    }

    @Column(name = "dname", length = 14)
    private String dname;

    public static ApplicationValidator.ResultValue<String> validateName(String deptno) {
        return ApplicationValidator.
                basicStringVerification(
                        "department name",
                        deptno,
                        null, 14,
                        null, false);
    }

    public static ApplicationValidator.ResultValue<String> validateLoc(String deptno) {
        return ApplicationValidator.
                basicStringVerification(
                        "department location",
                        deptno,
                        null, 14,
                        null, true);
    }


    @Column(name = "loc", length = 13)
    private String loc;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDname() {
        return dname;
    }

    public void setDname(String dname) {
        this.dname = dname;
    }

    public String getLoc() {
        return loc;
    }

    public void setLoc(String loc) {
        this.loc = loc;
    }


}