package com.example.tasktracker.service;

import com.example.tasktracker.model.Task;
import com.example.tasktracker.model.TaskStatus;
import com.example.tasktracker.repository.TaskRepository;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Сервис управления задачами.
 */
public class TaskService {

  private final TaskRepository repository;
  private final AtomicLong idGenerator = new AtomicLong();

  /**
   * Создает сервис поверх репозитория.
   *
   * @param repository хранилище задач
   */
  public TaskService(TaskRepository repository) {
    this.repository = Objects.requireNonNull(repository, "repository");
  }

  /**
   * Создает новую задачу.
   *
   * @param title название задачи
   * @param priority приоритет от 1 до 5
   * @return сохраненная задача
   */
  public Task createTask(String title, int priority) {
    return repository.save(new Task(idGenerator.incrementAndGet(), title, priority));
  }

  /**
   * Меняет статус задачи.
   *
   * @param id идентификатор задачи
   * @param status новый статус
   * @return обновленная задача
   */
  public Task changeStatus(long id, TaskStatus status) {
    Objects.requireNonNull(status, "status");
    Task task = requireTask(id);
    task.setStatus(status);
    return repository.save(task);
  }

  /**
   * Возвращает все задачи.
   *
   * @return список задач
   */
  public List<Task> findAll() {
    return repository.findAll();
  }

  /**
   * Ищет задачи по фрагменту названия без учета регистра.
   *
   * @param fragment искомый фрагмент
   * @return список найденных задач
   */
  public List<Task> findByTitle(String fragment) {
    if (fragment == null || fragment.isBlank()) {
      return List.of();
    }
    String normalized = fragment.toLowerCase(Locale.ROOT);
    return repository.findAll().stream()
        .filter(task -> task.getTitle().toLowerCase(Locale.ROOT).contains(normalized))
        .toList();
  }

  /**
   * Возвращает задачи с указанным статусом.
   *
   * @param status искомый статус
   * @return список задач
   */
  public List<Task> findByStatus(TaskStatus status) {
    Objects.requireNonNull(status, "status");
    return repository.findAll().stream()
        .filter(task -> task.getStatus() == status)
        .toList();
  }

  /**
   * Возвращает процент выполненных задач.
   *
   * @return доля выполненных задач в процентах
   */
  public double completionRate() {
    List<Task> tasks = repository.findAll();
    if (tasks.isEmpty()) {
      return 0.0;
    }
    long doneCount = tasks.stream().filter(Task::isDone).count();
    return (double) doneCount / tasks.size();  }

  /**
   * Возвращает средний приоритет задач.
   *
   * @return средний приоритет
   */
  public double averagePriority() {
    return repository.findAll().stream()
        .mapToInt(Task::getPriority)
        .average()
        .orElse(0.0);
  }

  private Task requireTask(long id) {
    return repository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Task not found: " + id));
  }
}