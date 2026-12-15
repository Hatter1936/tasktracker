package com.example.tasktracker.service;

import com.example.tasktracker.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Тесты сервиса отчётов.
 */
class ReportServiceTest {

  /**
   * Проверяет содержимое отчёта по статусам.
   */
  @Test
  void statusReportShouldContainHeader() {
    TaskService taskService = new TaskService(new TaskRepository());
    taskService.createTask("Test", 3);
    ReportService reportService = new ReportService(taskService);
    assertTrue(reportService.buildStatusReport().contains("Отчет по статусам"));
  }
}