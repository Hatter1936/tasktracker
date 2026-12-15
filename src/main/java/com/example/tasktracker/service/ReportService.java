package com.example.tasktracker.service;

import com.example.tasktracker.model.Task;
import com.example.tasktracker.model.TaskStatus;

import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class ReportService {

  private static final String LINE_SEPARATOR = System.lineSeparator();

  private final TaskService taskService;

  public ReportService(TaskService taskService) {
    this.taskService = Objects.requireNonNull(taskService, "taskService");
  }

  public String buildStatusReport() {
    StringBuilder report = new StringBuilder("Отчет по статусам").append(LINE_SEPARATOR);
    for (TaskStatus status : TaskStatus.values()) {
      appendSection(report, status.getDisplayName(), taskService.findByStatus(status));
    }
    report.append(String.format(Locale.ROOT, "Готовность: %.1f%%%s",
        taskService.completionRate(), LINE_SEPARATOR));
    return report.toString();
  }

  public String buildPriorityReport() {
    StringBuilder report = new StringBuilder("Отчет по приоритетам").append(LINE_SEPARATOR);
    for (int priority = Task.MAX_PRIORITY; priority >= Task.MIN_PRIORITY; priority--) {
      int currentPriority = priority;
      List<Task> tasks = taskService.findAll().stream()
          .filter(task -> task.getPriority() == currentPriority)
          .toList();
      appendSection(report, "Приоритет " + currentPriority, tasks);
    }
    report.append(String.format(Locale.ROOT, "Средний приоритет: %.2f%s",
        taskService.averagePriority(), LINE_SEPARATOR));
    return report.toString();
  }

  private void appendSection(StringBuilder report, String title, List<Task> tasks) {
    report.append(title).append(" (").append(tasks.size()).append(')').append(LINE_SEPARATOR);
    tasks.forEach(task -> report.append("  ").append(formatTask(task)).append(LINE_SEPARATOR));
  }

  private String formatTask(Task task) {
    return String.format(Locale.ROOT, "#%d %s [%s]",
        task.getId(), task.getTitle(), task.getStatus().getDisplayName());
  }
}