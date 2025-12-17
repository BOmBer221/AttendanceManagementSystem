package com.company.attendancemanagementsystem.entity;

import io.jmix.core.metamodel.datatype.EnumClass;

import org.springframework.lang.Nullable;


public enum StudentStatus implements EnumClass<String> {

    FULLTIME("F"),
    NEW_VALUE1("B");

    private final String id;

    StudentStatus(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static StudentStatus fromId(String id) {
        for (StudentStatus at : StudentStatus.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}