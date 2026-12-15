package com.example.tasktracker;

import com.example.tasktracker.model.Task;
import com.example.tasktracker.model.TaskStatus;
import com.example.tasktracker.repository.TaskRepository;
import com.example.tasktracker.service.ReportService;
import com.example.tasktracker.service.TaskService;
import java.util.logging.Logger;

/**
 * Точка входа приложения.
 */
public final class Main {

  private static final Logger LOG = Logger.getLogger(Main.class.getName());

  private Main() {
  }

  /**
   * Запускает демонстрацию работы сервиса.
   *
   * @param args аргументы командной строки
   */
  public static void main(String[] args) {
    TaskService taskService = new TaskService(new TaskRepository());
    taskService.createTask("Настроить Maven", 3);
    Task ciTask = taskService.createTask("Настроить GitHub Actions", 5);
    taskService.createTask("Написать модульные тесты", 4);
    taskService.changeStatus(ciTask.getId(), TaskStatus.DONE);

    ReportService reportService = new ReportService(taskService);
    LOG.info(reportService::buildStatusReport);
    LOG.info(reportService::buildPriorityReport);
  }
}