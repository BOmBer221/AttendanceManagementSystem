package com.company.attendancemanagementsystem.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@JmixEntity
@Table(name = "LESSONS")
@Entity
public class Lessons {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @InstanceName
    @JoinColumn(name = "SUBJECT_ID_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Subjects subject_id;

    @JoinColumn(name = "TEACHER_ID_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Teachers teacher_id;

    @JoinColumn(name = "GROUP_ID_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Groups group_id;

    @Column(name = "LESSON_DATE")
    private LocalDateTime lesson_date;

    @Column(name = "LESSON_TYPE")
    private String lesson_type;

    @Column(name = "CLASSROOM")
    private String classroom;

    @Column(name = "CREATE_DATE")
    private LocalDate create_date;

    public void setLesson_type(Lesson_type lesson_type) {
        this.lesson_type = lesson_type == null ? null : lesson_type.getId();
    }

    public Lesson_type getLesson_type() {
        return lesson_type == null ? null : Lesson_type.fromId(lesson_type);
    }

    public void setGroup_id(Groups group_id) {
        this.group_id = group_id;
    }
    public Groups getGroup_id() {
        return group_id;
    }

    public void setSubject_id(Subjects subject_id) {
        this.subject_id = subject_id;
    }
    public Subjects getSubject_id() {
        return subject_id;
    }

    public void setTeacher_id(Teachers teacher_id) {
        this.teacher_id = teacher_id;
    }
    public Teachers getTeacher_id() {
        return teacher_id;
    }

    public LocalDate getCreate_date() {
        return create_date;
    }
    public void setCreate_date(LocalDate create_date) {
        this.create_date = create_date;
    }

    public String getClassroom() {
        return classroom;
    }
    public void setClassroom(String classroom) {
        this.classroom = classroom;
    }

    public LocalDateTime getLesson_date() {
        return lesson_date;
    }
    public void setLesson_date(LocalDateTime lesson_date) {
        this.lesson_date = lesson_date;
    }

    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
}