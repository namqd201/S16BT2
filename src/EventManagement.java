import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EventManagement {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Event> events = new ArrayList<>();
    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public static void main(String[] args) {

        while (true) {
            System.out.print("\nNhập tên sự kiện (hoặc 'exit' để thoát): ");
            String name = scanner.nextLine().trim();

            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            if (name.isEmpty()) {
                System.out.println("Can not enter empty string");
                continue;
            }

            LocalDateTime start = inputDate("Nhập thời gian bắt đầu (dd-MM-yyyy HH:mm): ");
            LocalDateTime end = inputDate("Nhập thời gian kết thúc (dd-MM-yyyy HH:mm): ");

            if (end.isBefore(start)) {
                System.out.println("Thời gian kết thúc phải sau thời gian bắt đầu!");
                continue;
            }

            events.add(new Event(name, start, end));
            System.out.println("Thêm sự kiện thành công!");
        }

        // ===== SAU KHI EXIT → IN DANH SÁCH =====
        printAllEvents();
    }

    // ================= INPUT DATE =================
    private static LocalDateTime inputDate(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                return LocalDateTime.parse(input, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Enter not valid date");
            }
        }
    }

    // ================= PRINT EVENTS =================
    private static void printAllEvents() {
        System.out.println("\n====== DANH SÁCH SỰ KIỆN ======");

        if (events.isEmpty()) {
            System.out.println("📭 Không có sự kiện nào.");
            return;
        }

        events.forEach(System.out::println);
    }
}
