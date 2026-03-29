package com.example.exercise09;

import java.time.LocalDate;

public class Task {
    private int id;
    private String title;
    private User assignedTo; // Liên kết object (Aggregation)
    private LocalDate dueDate;
    private boolean completed;

    public Task(int id, String title, User assignedTo, LocalDate dueDate, boolean completed) {
        this.id = id;
        this.title = title;
        this.assignedTo = assignedTo;
        this.dueDate = dueDate;
        this.completed = completed;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public User getAssignedTo() {
        return assignedTo;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    @Override
    public String toString() {
        String status = completed ? "Đã xong" : "Chưa xong";
        return String.format("Task[ID: %d | %-20s | Phụ trách: %-5s | Hạn: %s | Trạng thái: %s]",
                id, title, assignedTo.getName(), dueDate, status);
    }
}
