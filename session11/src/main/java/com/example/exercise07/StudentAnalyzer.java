package com.example.exercise07;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StudentAnalyzer {
    public Map<String, Long> countStudentsByMajor(List<Student> students) {
        return students.stream()
                .collect(Collectors.groupingBy(
                        Student::getMajor, // Tiêu chí gom nhóm (Tương đương s -> s.getMajor())
                        Collectors.counting() // Hành động cho các phần tử cùng nhóm (Đếm)
                ));
    }
}
