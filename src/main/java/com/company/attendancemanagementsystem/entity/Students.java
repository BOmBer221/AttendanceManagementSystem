package com.company.attendancemanagementsystem.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

@JmixEntity
@Table(name = "STUDENT", indexes = {
        @Index(name = "IDX_STUDENT_", columnList = "")
})
@Entity
public class Students {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @JoinColumn(name = "GROUP_ID_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Groups group_id;

    @Column(name = "STUDENT_NUMBER")
    private String student_number;

    @Column(name = "LAST_NAME")
    private String last_name;

    @Column(name = "FIRST_NAME")
    private String first_name;

    @Column(name = "MIDDLE_NAME")
    private String middle_name;

    @Temporal(TemporalType.DATE)
    @Column(name = "BITH_DATE")
    private Date bith_date;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "PHONE")
    private String phone;

    @Temporal(TemporalType.DATE)
    @Column(name = "ENROLLMENT_DATE")
    private Date enrollment_date;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "CREATE_DATE")
    private LocalDateTime create_date;

    @InstanceName
    public String getInstanceName() {
        return last_name + " " + first_name +
                (middle_name != null ? " " + middle_name : "");
    }


    public void setGroup_id(Groups group_id) {
        this.group_id = group_id;
    }
    public Groups getGroup_id() {
        return group_id;
    }

    public LocalDateTime getCreate_date() {
        return create_date;
    }
    public void setCreate_date(LocalDateTime create_date) {
        this.create_date = create_date;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public Date getEnrollment_date() {
        return enrollment_date;
    }
    public void setEnrollment_date(Date enrollment_date) {
        this.enrollment_date = enrollment_date;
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

    public Date getBith_date() {
        return bith_date;
    }
    public void setBith_date(Date bith_date) {
        this.bith_date = bith_date;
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

    public void setStudent_number(String student_number) {
        this.student_number = student_number;
    }
    public String getStudent_number() {
        return student_number;
    }

    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }

}