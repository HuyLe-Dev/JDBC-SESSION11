package com.example.exercise09;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. Khởi tạo danh sách User (Dùng 'var' cho code gọn, giống 'const' trong TS)
        var u1 = new User(1, "Quý", "quy@example.com");
        var u2 = new User(2, "Lan", null); // Truyền null cố ý để test Optional
        var u3 = new User(3, "Huyền", "huyen@example.com");

        var users = List.of(u1, u2, u3);

        // 2. Khởi tạo danh sách Task
        var tasks = List.of(
                new Task(1, "Viết báo cáo", u1, LocalDate.of(2025, 3, 20), false),
                new Task(2, "Thiết kế slide", u1, LocalDate.of(2025, 3, 25), true),
                new Task(3, "Họp nhóm", u2, LocalDate.of(2025, 3, 18), false),
                new Task(4, "Nộp tài liệu", u3, LocalDate.of(2025, 3, 22), true),
                new Task(5, "Chuẩn bị thuyết trình", u2, LocalDate.of(2025, 3, 19), true));

        var taskService = new TaskService();
        // Giả sử hôm nay là ngày 24/03/2025 để test chức năng "quá hạn"
        var mockToday = LocalDate.of(2025, 3, 24);

        System.out.println("=== 1. CÔNG VIỆC QUÁ HẠN VÀ CHƯA HOÀN THÀNH (Tính đến " + mockToday + ") ===");
        var overdueTasks = taskService.getOverdueAndIncompleteTasks(tasks, mockToday);
        if (overdueTasks.isEmpty()) {
            System.out.println("Không có công việc nào quá hạn.");
        } else {
            overdueTasks.forEach(System.out::println);
        }

        System.out.println("\n=== 2. THỐNG KÊ CÔNG VIỆC ĐÃ HOÀN THÀNH ===");
        long completedCount = taskService.countCompletedTasks(tasks);
        System.out.println("=> Số lượng công việc đã hoàn thành: " + completedCount);

        System.out.println("\n=== 3. DANH SÁCH NGƯỜI DÙNG KÈM EMAIL ===");
        // Method toString() của User đã xử lý an toàn khối Optional email
        users.forEach(System.out::println);
    }
}
