package com.example.exercise02;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Alice", 20, 8.5),
                new Student("Bob", 22, 7.8),
                new Student("Charlie", 19, 9.2),
                new Student("David", 21, 6.7));


        List<Student> sortedStudentsByName = students.stream()
                .sorted((s1, s2) -> s1.name().compareTo(s2.name())).filter(s -> s.grade() > 7.0)
                .toList();
        sortedStudentsByName.forEach(s -> System.out.println("Student: " + s.name() + ", Grade: " + s.grade()));
    }
}
