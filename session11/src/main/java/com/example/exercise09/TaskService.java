package com.example.exercise09;

import java.time.LocalDate;
import java.util.List;

public class TaskService {
    /**
     * Lấy danh sách công việc chưa hoàn thành VÀ đã quá hạn so với ngày truyền vào.
     */
    public List<Task> getOverdueAndIncompleteTasks(List<Task> tasks, LocalDate currentDate) {
        return tasks.stream()
                .filter(t -> !t.isCompleted()) // Chưa hoàn thành
                .filter(t -> t.getDueDate().isBefore(currentDate)) // Đã quá hạn
                .toList(); // Java 16+
    }

    /**
     * Đếm số lượng công việc đã hoàn thành.
     */
    public long countCompletedTasks(List<Task> tasks) {
        return tasks.stream()
                .filter(Task::isCompleted) // Method reference: tương đương t -> t.isCompleted()
                .count();
    }
}
