package com.company.attendancemanagementsystem.entity;

import io.jmix.core.metamodel.datatype.EnumClass;

import org.springframework.lang.Nullable;


public enum Lesson_type implements EnumClass<String> {

    LECTURE("L"),
    PRACTICE("P"),
    EXAM("E"),
    TEST("T");

    private final String id;

    Lesson_type(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static Lesson_type fromId(String id) {
        for (Lesson_type at : Lesson_type.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}