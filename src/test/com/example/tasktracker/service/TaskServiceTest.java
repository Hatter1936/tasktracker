package com.example.tasktracker.service;

import com.example.tasktracker.model.Task;
import com.example.tasktracker.model.TaskStatus;
import com.example.tasktracker.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Тесты сервиса задач.
 */
class TaskServiceTest {

  private TaskService taskService;

  /**
   * Подготавливает сервис перед каждым тестом.
   */
  @BeforeEach
  void setUp() {
    taskService = new TaskService(new TaskRepository());
  }

  /**
   * Проверяет выдачу уникальных идентификаторов.
   */
  @Test
  void createTaskShouldAssignUniqueId() {
    Task first = taskService.createTask("First", 3);
    Task second = taskService.createTask("Second", 4);
    assertNotEquals(first.getId(), second.getId());
  }

  /**
   * Проверяет нулевой процент готовности пустого хранилища.
   */
  @Test
  void completionRateShouldReturnZeroForEmptyRepository() {
    assertEquals(0.0, taskService.completionRate());
  }

  /**
   * Проверяет расчёт процента выполненных задач.
   */
  @Test
  void completionRateShouldReturnPercentageOfDoneTasks() {
    Task first = taskService.createTask("First", 3);
    taskService.createTask("Second", 4);
    taskService.changeStatus(first.getId(), TaskStatus.DONE);
    assertEquals(50.0, taskService.completionRate());
  }

  /**
   * Проверяет регистронезависимый поиск.
   */
  @Test
  void findByTitleShouldIgnoreCase() {
    taskService.createTask("GitHub Actions", 5);
    assertTrue(taskService.findByTitle("github").size() == 1);
  }
}