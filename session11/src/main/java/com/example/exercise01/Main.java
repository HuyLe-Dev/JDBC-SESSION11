package com.example.exercise01;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 7, 8, 9, 10);

        numbers.stream().forEach(n -> System.out.println(n));

        int sum = numbers.stream().mapToInt(n -> n).sum();
        System.out.println("Sum: " + sum);

        List<Integer> displayEvenNumber = numbers.stream().filter(n -> n % 2 == 0).toList();
        displayEvenNumber.forEach(n -> System.out.println("Even number: " + n));
    }
}