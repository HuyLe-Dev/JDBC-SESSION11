package com.example.exercise03;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var chatService = new ChatService();
        var scanner = new Scanner(System.in);
        // Định nghĩa format ngày chuẩn để đối chiếu khi user nhập
        var dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        while (true) {
            System.out.println("Nhập tên người gửi (hoặc 'exit' để thoát):");
            var sender = scanner.nextLine().trim();

            if (sender.equalsIgnoreCase("exit")) {
                System.out.println("👋 Đã thoát ứng dụng chat.");
                break;
            }

            System.out.println("Nhập nội dung tin nhắn:");
            var content = scanner.nextLine().trim();

            // Lưu tin nhắn vào hệ thống
            chatService.sendMessage(sender, content);

            System.out.println(
                    "Nhập 'history' để xem lịch sử, hoặc 'filter' để lọc tin nhắn theo người gửi, hoặc 'date' để lọc theo ngày:");
            var action = scanner.nextLine().trim().toLowerCase();

            switch (action) {
                case "history" -> {
                    System.out.println("Lịch sử chat:");
                    displayMessages(chatService.getHistory());
                }
                case "filter" -> {
                    System.out.println("Nhập tên người gửi để lọc:");
                    var targetSender = scanner.nextLine().trim();
                    System.out.println("Tin nhắn từ " + targetSender + ":");
                    displayMessages(chatService.filterBySender(targetSender));
                }
                case "date" -> {
                    System.out.println("Nhập ngày (dd-MM-yyyy):");
                    var dateStr = scanner.nextLine().trim();
                    try {
                        // Ép kiểu chuỗi sang LocalDate. Nếu sai format, sẽ văng lỗi
                        // DateTimeParseException
                        var targetDate = LocalDate.parse(dateStr, dateFormatter);
                        System.out.println("Tin nhắn trong ngày " + targetDate + ":");
                        displayMessages(chatService.filterByDate(targetDate));
                    } catch (DateTimeParseException e) {
                        System.out
                                .println("❌ Lỗi: Định dạng ngày không hợp lệ! Vui lòng sử dụng định dạng dd-MM-yyyy.");
                    }
                }
                default -> {
                    // Nếu user nhập linh tinh, cứ bỏ qua và lặp lại vòng gửi tin nhắn mới
                }
            }
            System.out.println(); // In dòng trống cho dễ nhìn giữa các lần chat
        }

        scanner.close();
    }

    /**
     * Helper method để in danh sách tin nhắn, tránh lặp lại code.
     */
    private static void displayMessages(List<Message> messageList) {
        if (messageList.isEmpty()) {
            System.out.println("(Không có tin nhắn nào)");
        } else {
            // Tương đương: messageList.forEach(m => console.log(m.toString()))
            messageList.forEach(System.out::println);
        }
    }
}
