package com.example.exercise05;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public static void main(String[] args) {
        var manager = new EventManager();
        var scanner = new Scanner(System.in);

        while (true) {
            // Bước 1: Lấy tên sự kiện & Validate rỗng
            var eventName = promptEventName(scanner);
            
            // Xử lý lệnh thoát
            if (eventName.equalsIgnoreCase("exit")) {
                break;
            }

            // Bước 2: Lấy thời gian bắt đầu & kết thúc (Validate format Date)
            var startDate = promptDateTime(scanner, "Nhập thời gian bắt đầu (dd-MM-yyyy HH:mm):");
            var endDate = promptDateTime(scanner, "Nhập thời gian kết thúc (dd-MM-yyyy HH:mm):");

            // Lưu ý thêm từ Senior: Ở dự án thực tế, chỗ này nên có thêm 1 logic check 
            // startDate.isBefore(endDate) để đảm bảo thời gian kết thúc phải lớn hơn bắt đầu.
            // Tuy nhiên tôi tuân thủ tuyệt đối đề bài nên không nhét thêm ngoại lệ này vào.

            // Bước 3: Lưu Event
            manager.addEvent(new Event(eventName, startDate, endDate));
        }

        // Bước 4: In danh sách sự kiện sau khi thoát
        System.out.println("Danh sách sự kiện:");
        
        // Tương đương: events.forEach(e => console.log(e.toString()))
        manager.getAllEvents().forEach(System.out::println); 
        
        scanner.close();
    }

    // ==========================================
    // MIDDLEWARE / INPUT HELPERS
    // ==========================================

    /**
     * Hàm helper ép người dùng nhập tên hợp lệ, không được để trống.
     */
    private static String promptEventName(Scanner scanner) {
        while (true) {
            System.out.println("Nhập tên sự kiện (hoặc 'exit' để thoát):");
            var input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                System.out.println("Can not enter empty string");
            } else {
                return input;
            }
        }
    }

    /**
     * Hàm helper ép người dùng nhập đúng định dạng ngày giờ.
     * Sử dụng try/catch để bắt lỗi Parse.
     */
    private static LocalDateTime promptDateTime(Scanner scanner, String message) {
        while (true) {
            System.out.println(message);
            var input = scanner.nextLine().trim();
            
            try {
                // Thử ép kiểu chuỗi thành LocalDateTime dựa trên Formatter
                return LocalDateTime.parse(input, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                // Bắt lỗi nếu sai format (chứa chữ, sai vị trí ngày tháng...)
                System.out.println("Enter not valid date");
            }
        }
    }
}
