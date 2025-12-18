package com.company.attendancemanagementsystem.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@JmixEntity
@Table(name = "TEACHERS")
@Entity
public class Teachers {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @Column(name = "EMPLOYEE_NUMBER")
    private String employee_number;

    @Column(name = "LAST_NAME")
    private String last_name;

    @Column(name = "FIRST_NAME")
    private String first_name;

    @Column(name = "MIDDLE_NAME")
    private String middle_name;

    @Column(name = "ACADEMIC_DEGREE")
    private String academic_degree;

    @Column(name = "DEPARTMENT")
    private String department;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "PHONE")
    private String phone;


    @InstanceName
    public String getInstanceName() {
        return last_name + " " + first_name +
                (middle_name != null ? " " + middle_name : "");
    }

    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }

    public String getAcademic_degree() {
        return academic_degree;
    }
    public void setAcademic_degree(String academic_degree) {
        this.academic_degree = academic_degree;
    }

    public String getMiddle_name() {
        return middle_name;
    }
    public void setMiddle_name(String middle_name) {
        this.middle_name = middle_name;
    }

    public String getFirst_name() {
        return first_name;
    }
    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getLast_name() {
        return last_name;
    }
    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public String getEmployee_number() {
        return employee_number;
    }
    public void setEmployee_number(String employee_number) {
        this.employee_number = employee_number;
    }

    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
}