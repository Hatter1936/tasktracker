package com.example.tasktracker.model;

import java.util.Objects;

public class Task {

  public static final int MIN_PRIORITY = 1;
  public static final int MAX_PRIORITY = 5;

  private final long id;
  private final String title;
  private final int priority;
  private TaskStatus status;

  public Task(long id, String title, int priority) {
    this.id = id;
    this.title = title;
    this.priority = priority;
    this.status = TaskStatus.NEW;
  }

  public static Task create(long id, String title, int priority) {
    if (title == null || title.isBlank()) {
      throw new IllegalArgumentException("Task title must not be blank");
    }
    if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
      throw new IllegalArgumentException(
          "Priority must be in range " + MIN_PRIORITY + "..." + MAX_PRIORITY);
    }
    return new Task(id, title, priority);
  }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getPriority() {
        return priority;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = Objects.requireNonNull(status, "status");
    }

    public boolean isDone() {
        return status == TaskStatus.DONE;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Task task)) {
            return false;
        }
        return id == task.id;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(id);
    }

    @Override
    public String toString() {
        return String.format("Task{id=%d, title='%s', priority=%d, status=%s}",
                id, title, priority, status);
    }
}