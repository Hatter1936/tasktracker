package com.example.tasktracker.model;

public enum TaskStatus {

    NEW("Новая"),
    IN_PROGRESS("В работе"),
    DONE("Завершена");

    private final String displayName;

    TaskStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}