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
@Table(name = "SUBJECTS")
@Entity
public class Subjects {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @InstanceName
    @Column(name = "SUBJECT_NAME")
    private String subject_name;

    @Column(name = "TOTAL_HOURS")
    private Integer total_hours;

    @Column(name = "LECTURE_HOURS")
    private Integer lecture_hours;

    @Column(name = "PRACTICE_HOURS")
    private Integer practice_hours;

    @Column(name = "DESCRIPTION")
    private String description;

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getPractice_hours() {
        return practice_hours;
    }
    public void setPractice_hours(Integer practice_hours) {
        this.practice_hours = practice_hours;
    }

    public void setLecture_hours(Integer lecture_hours) {
        this.lecture_hours = lecture_hours;
    }
    public Integer getLecture_hours() {
        return lecture_hours;
    }

    public Integer getTotal_hours() {
        return total_hours;
    }
    public void setTotal_hours(Integer total_hours) {
        this.total_hours = total_hours;
    }

    public String getSubject_name() {
        return subject_name;
    }
    public void setSubject_name(String subject_name) {
        this.subject_name = subject_name;
    }

    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
}