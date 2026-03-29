package com.example.exercise05;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Event {
    private String name;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    public Event(String name, LocalDateTime startDate, LocalDateTime endDate) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // --- Getters & Setters ---
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    @Override
    public String toString() {
        // Tái sử dụng formatter để hiển thị đúng định dạng đầu ra như yêu cầu đề bài
        var formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

        return String.format("Event{name='%s', startDate=%s, endDate=%s}",
                name,
                startDate.format(formatter),
                endDate.format(formatter));
    }
}
