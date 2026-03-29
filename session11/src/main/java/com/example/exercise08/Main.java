package com.example.exercise08;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Init data như đề bài
        var orders = List.of(
                new Order(1, "Quý", LocalDate.of(2025, 3, 20), LocalDate.of(2025, 3, 25)),
                new Order(2, "Lan", LocalDate.of(2025, 3, 21), null),
                new Order(3, "Minh", LocalDate.of(2025, 3, 22), LocalDate.of(2025, 3, 23)),
                new Order(4, "Huyền", LocalDate.of(2025, 3, 23), null),
                new Order(5, "Việt", LocalDate.of(2025, 3, 23), LocalDate.of(2025, 3, 30)));

        var service = new OrderService();

        System.out.println("=== 1. DANH SÁCH ĐƠN HÀNG ĐÃ GIAO ===");
        service.getDeliveredOrders(orders)
                .forEach(o -> System.out.println(o.toDisplayString()));

        System.out.println("\n=== 2. DANH SÁCH ĐƠN HÀNG CHƯA GIAO ===");
        service.getUndeliveredOrders(orders)
                .forEach(o -> System.out.println(o.toDisplayString()));

        System.out.println("\n=== 3. ĐẾM ĐƠN HÀNG ĐÃ GIAO TRONG KHOẢNG (17/03/2025 - 23/03/2025) ===");
        var startDate = LocalDate.of(2025, 3, 17);
        var endDate = LocalDate.of(2025, 3, 23);
        long count = service.countDeliveredOrdersInRange(orders, startDate, endDate);
        System.out.println("=> Số lượng đơn hàng: " + count);

        System.out.println("\n=== 4. IN THÔNG TIN TOÀN BỘ ĐƠN HÀNG ===");
        orders.forEach(o -> System.out.println(o.toDisplayString()));
    }
}
