package com.example.exercise08;

import java.time.LocalDate;
import java.util.List;

public class OrderService {
    public List<Order> getDeliveredOrders(List<Order> orders) {
        return orders.stream()
                // .isPresent() trả về true nếu Optional chứa dữ liệu
                .filter(o -> o.getDeliveryDate().isPresent())
                .toList();
    }

    public List<Order> getUndeliveredOrders(List<Order> orders) {
        return orders.stream()
                // .isEmpty() (Java 11+) trả về true nếu Optional rỗng
                .filter(o -> o.getDeliveryDate().isEmpty())
                .toList();
    }

    public long countDeliveredOrdersInRange(List<Order> orders, LocalDate startDate, LocalDate endDate) {
        return orders.stream()
                .filter(o -> o.getDeliveryDate().isPresent())
                .filter(o -> {
                    LocalDate delivery = o.getDeliveryDate().get(); // An toàn gọi .get() vì đã check isPresent() ở trên
                    // Nằm trong khoảng (Bao gồm cả ngày bắt đầu và kết thúc)
                    return !delivery.isBefore(startDate) && !delivery.isAfter(endDate);
                })
                .count(); // Hàm chốt sổ của Stream API để đếm số lượng
    }
}
