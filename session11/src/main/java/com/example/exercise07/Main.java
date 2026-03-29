package com.example.exercise07;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // Sử dụng 'var' (Java 10+) và List.of() (Java 9+) để tạo Immutable List nhanh
        // gọn
        var students = List.of(
                new Student("Quý", "IT", 8.5),
                new Student("Lan", "Business", 7.2),
                new Student("Minh", "IT", 9.0),
                new Student("Huyền", "Design", 6.8),
                new Student("Long", "IT", 7.9),
                new Student("Trang", "Business", 8.1),
                new Student("Việt", "IT", 8.0),
                new Student("Tú", "Design", 7.5),
                new Student("Phúc", "Business", 6.9),
                new Student("An", "AI", 9.5));

        var analyzer = new StudentAnalyzer();

        // 1. Lấy kết quả thống kê từ Service
        var statsMap = analyzer.countStudentsByMajor(students);

        System.out.println("=== THỐNG KÊ SỐ LƯỢNG SINH VIÊN THEO CHUYÊN NGÀNH ===");

        // 2. Sắp xếp Map theo Value giảm dần và In kết quả
        statsMap.entrySet().stream()
                // So sánh theo Value (Số lượng) và đảo ngược (reversed) để xếp từ lớn đến bé
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                // In ra với định dạng căn lề (sử dụng %-10s để pad khoảng trắng cho đều nhau)
                .forEach(entry -> System.out.printf("Chuyên ngành: %-10s | Số lượng: %d%n",
                        entry.getKey(), entry.getValue()));
    }
}
