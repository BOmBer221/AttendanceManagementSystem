package com.company.attendancemanagementsystem.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

@JmixEntity
@Table(name = "GROUPS")
@Entity
public class Groups {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @InstanceName
    @Column(name = "GROUP_NAME")
    private String group_name;

    @Column(name = "COURSE_NUMBER")
    private Integer course_number;

    @Column(name = "FACULTY")
    private String faculty;

    @Column(name = "SPECIALTY")
    private String specialty;

    @Temporal(TemporalType.DATE)
    @Column(name = "ADMISSION_YESR")
    private Date admission_yesr;

    @Temporal(TemporalType.DATE)
    @Column(name = "GRADUATION_YEAR")
    private Date graduation_year;

    @Column(name = "CREATE_DATE")
    private LocalDateTime create_date;

    public void setGraduation_year(Date graduation_year) {
        this.graduation_year = graduation_year;
    }

    public Date getGraduation_year() {
        return graduation_year;
    }

    public void setAdmission_yesr(Date admission_yesr) {
        this.admission_yesr = admission_yesr;
    }

    public Date getAdmission_yesr() {
        return admission_yesr;
    }

    public LocalDateTime getCreate_date() {
        return create_date;
    }
    public void setCreate_date(LocalDateTime create_date) {
        this.create_date = create_date;
    }

    public String getSpecialty() {
        return specialty;
    }
    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getFaculty() {
        return faculty;
    }
    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public Integer getCourse_number() {
        return course_number;
    }
    public void setCourse_number(Integer course_number) {
        this.course_number = course_number;
    }

    public String getGroup_name() {
        return group_name;
    }
    public void setGroup_name(String group_name) {
        this.group_name = group_name;
    }

    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
}