package com.company.attendancemanagementsystem.entity;

import io.jmix.core.metamodel.annotation.JmixEntity;

@JmixEntity
public class AttendanceDTO {
    private Students student;
    private String status;

    public Attendance_status getStatus() {
        return status == null ? null : Attendance_status.fromId(status);
    }

    public void setStatus(Attendance_status status) {
        this.status = status == null ? null : status.getId();
    }

    public Students getStudent() {
        return student;
    }

    public void setStudent(Students student) {
        this.student = student;
    }

}