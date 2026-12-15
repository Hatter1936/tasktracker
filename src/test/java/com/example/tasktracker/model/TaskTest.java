package com.example.tasktracker.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Тесты модели задачи.
 */
class TaskTest {

  /**
   * Проверяет отказ при пустом названии.
   */
  @Test
  void shouldRejectBlankTitle() {
    assertThrows(IllegalArgumentException.class, () -> new Task(1L, "  ", 3));
  }

  /**
   * Проверяет отказ при приоритете вне диапазона.
   */
  @Test
  void shouldRejectPriorityOutOfRange() {
    assertThrows(IllegalArgumentException.class, () -> new Task(1L, "Task", 6));
  }

  /**
   * Проверяет статус по умолчанию.
   */
  @Test
  void shouldHaveNewStatusByDefault() {
    assertEquals(TaskStatus.NEW, new Task(1L, "Task", 3).getStatus());
  }

  /**
   * Проверяет определение завершённой задачи.
   */
  @Test
  void shouldDetectDoneTask() {
    Task task = new Task(1L, "Task", 3);
    task.setStatus(TaskStatus.DONE);
    assertTrue(task.isDone());
  }
}