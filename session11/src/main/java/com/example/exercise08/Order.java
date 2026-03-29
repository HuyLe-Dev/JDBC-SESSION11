package com.example.exercise08;

import java.time.LocalDate;
import java.util.Optional;

public class Order {
    private int id;
    private String customerName;
    private LocalDate createdDate;

    // Sử dụng Optional để "đánh dấu" rằng trường này có thể không có giá trị
    private Optional<LocalDate> deliveryDate;

    // Constructor rỗng
    public Order() {
        // Nguyên tắc: Không bao giờ để biến Optional bị null. Default phải là empty.
        this.deliveryDate = Optional.empty();
    }

    // Constructor đầy đủ
    public Order(int id, String customerName, LocalDate createdDate, LocalDate deliveryDate) {
        this.id = id;
        this.customerName = customerName;
        this.createdDate = createdDate;
        // Bọc tham số lại. Nếu deliveryDate truyền vào là null -> thành
        // Optional.empty()
        this.deliveryDate = Optional.ofNullable(deliveryDate);
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public Optional<LocalDate> getDeliveryDate() {
        return deliveryDate;
    }

    public String toDisplayString() {
        // Tương đương TS: const dateStr = deliveryDate ? deliveryDate.toString() :
        // "Chưa giao";
        String deliveryStr = deliveryDate
                .map(LocalDate::toString) // Nếu có giá trị, chuyển thành String
                .orElse("Chưa giao"); // Nếu empty, dùng giá trị mặc định

        return String.format("ID: %-2d | Tên KH: %-10s | Ngày đặt: %s | Ngày giao: %s",
                id, customerName, createdDate, deliveryStr);
    }
}
