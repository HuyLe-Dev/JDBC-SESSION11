package com.example.exercise09;

import java.util.Optional;

public class User {
    private int id;
    private String name;
    private Optional<String> email;

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        // Bọc chuỗi email vào Optional. Nếu email là null -> Optional.empty()
        this.email = Optional.ofNullable(email);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Optional<String> getEmail() {
        return email;
    }

    @Override
    public String toString() {
        // Tương đương TS: const emailStr = email ?? "Không có email";
        String emailStr = email.orElse("Không có email");
        return String.format("User[Tên: %s, Email: %s]", name, emailStr);
    }
}
