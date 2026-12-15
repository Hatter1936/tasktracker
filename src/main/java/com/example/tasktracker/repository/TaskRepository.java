package com.example.tasktracker.repository;

import com.example.tasktracker.model.Task;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class TaskRepository {

  private final Map<Long, Task> storage = new LinkedHashMap<>();

  public Task save(Task task) {
    Objects.requireNonNull(task, "task");
    storage.put(task.getId(), task);
    return task;
  }

  public Optional<Task> findById(long id) {
    return Optional.ofNullable(storage.get(id));
  }

  public List<Task> findAll() {
    return List.copyOf(storage.values());
  }

  public boolean deleteById(long id) {
    return storage.remove(id) != null;
  }

  public int count() {
    return storage.size();
  }
}