package org.dg.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.dg.utils.ApplicationValidator;

import java.time.LocalDate;

@Entity
@Table(name = "users")
public class User {
    @Id
    @Column(name = "code", nullable = false, length = 8)
    private String code;

    public static ApplicationValidator.ResultValue<String> validateCode(String code) {
        return ApplicationValidator.basicStringVerification("user code", code, null, 8, null, false);
    }

    @Column(name = "name", nullable = false, length = 25)
    private String name;

    public static ApplicationValidator.ResultValue<String> validateName(String name) {
        return ApplicationValidator.basicStringVerification("user name", name, null, 25, null, false);
    }

    @Column(name = "surname", nullable = false, length = 25)
    private String surname;

    public static ApplicationValidator.ResultValue<String> validateSurname(String name) {
        return ApplicationValidator.basicStringVerification("user name", name, null, 25, null, false);
    }

    @Column(name = "birthdate")
    private LocalDate birthdate;

    public static ApplicationValidator.ResultValue<LocalDate> validateBirthDate(String date, LocalDate min, LocalDate max) {
        return ApplicationValidator.basicDateVerification("user birth date", date, min, max,true);
    }


    @Column(name = "fined")
    private LocalDate fined;

    public static ApplicationValidator.ResultValue<LocalDate> validateFinedDate(String date, LocalDate min, LocalDate max) {
        return ApplicationValidator.basicDateVerification("user fined date", date, min, max,true);
    }


    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    public LocalDate getFined() {
        return fined;
    }

    public void setFined(LocalDate fined) {
        this.fined = fined;
    }

}