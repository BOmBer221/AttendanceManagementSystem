package com.company.attendancemanagementsystem.entity;

import io.jmix.core.metamodel.datatype.EnumClass;

import org.springframework.lang.Nullable;


public enum Attendance_status implements EnumClass<String> {

    ATTENDED("A"),
    ABSENCE("AB"),
    ABSENCEFORREASON("AFR");

    private final String id;

    Attendance_status(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static Attendance_status fromId(String id) {
        for (Attendance_status at : Attendance_status.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}