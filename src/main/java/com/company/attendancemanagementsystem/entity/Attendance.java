package com.company.attendancemanagementsystem.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

import java.util.UUID;

@JmixEntity
@Table(name = "ATTENDANCE")
@Entity
public class Attendance {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @JoinColumn(name = "LESSON_ID_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Lessons lesson_id;

    @JoinColumn(name = "STUDENT_ID_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Students student_id;

    @Column(name = "ATTENDANCE_STATUS")
    private String attendance_status;

    @Column(name = "COMMENTS")
    private String comments;

    @Column(name = "MARKED_BY")
    private String marked_by;

    public void setLesson_id(Lessons lesson_id) {
        this.lesson_id = lesson_id;
    }

    public Lessons getLesson_id() {
        return lesson_id;
    }

    public void setAttendance_status(Attendance_status attendance_status) {
        this.attendance_status = attendance_status == null ? null : attendance_status.getId();
    }

    public Attendance_status getAttendance_status() {
        return attendance_status == null ? null : Attendance_status.fromId(attendance_status);
    }

    public void setStudent_id(Students student_id) {
        this.student_id = student_id;
    }
    public Students getStudent_id() {
        return student_id;
    }

    public String getMarked_by() {
        return marked_by;
    }
    public void setMarked_by(String marked_by) {
        this.marked_by = marked_by;
    }

    public String getComments() {
        return comments;
    }
    public void setComments(String comments) {
        this.comments = comments;
    }

    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
}