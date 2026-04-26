package com.school.schoolproject.model.enums;

import lombok.Getter;

@Getter
public enum UserRole {
    ADMIN("ادمین"),
    MANAGER("مدیر"),
    STUDENT("دانش اموز");

    private final String title;

    UserRole(String title) {
        this.title = title;
    }
}
