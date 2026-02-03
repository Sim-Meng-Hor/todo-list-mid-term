package Util;

import model.Priority;
import model.Status;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputUtil {

    private static Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // Get text input
    public static String getText(String label) {
        ViewUtil.print(label + "-> ", false);
        return scanner.nextLine();
    }

    public static void pressEnterToContinue() {
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }


    public static String getOptionalText(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }




    public static LocalDate getOptionalDate(String message) {
        try {

        System.out.print(message);
        String input = scanner.nextLine().trim();
            System.out.println(input);

        if (input.isEmpty()) return null;

            return LocalDate.parse(input); // expects yyyy-MM-dd
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format! Use yyyy-MM-dd.");
            return getOptionalDate(message); // retry
        }
    }


    public static LocalDate getFutureDate(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("❌ Due date is required! Please enter a valid future date.");
                continue; // force user to enter
            }

            try {
                LocalDate date = LocalDate.parse(input); // yyyy-MM-dd format
                LocalDate today = LocalDate.now();

                if (date.isBefore(today)) {
                    System.out.println("❌ Due date cannot be in the past. Please enter a valid future date.");
                    continue; // ask again
                }

                return date; // valid date

            } catch (DateTimeParseException e) {
                System.out.println("❌ Invalid date format! Use yyyy-MM-dd.");
            }
        }
    }



    // Get status input (Not Started, In Progress, Done)
    public static Status getStatus() {
        while (true) {
            System.out.print("Status (NOT_STARTED, IN_PROGRESS, DONE): ");
            String input = scanner.nextLine().toUpperCase();

            try {
                return Status.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("❌ Invalid status");
            }
        }
    }


    // Get priority input
    public static Priority getPriority() {
        while (true) {
            System.out.print("Priority (LOW, MEDIUM, HIGH): ");
            String input = scanner.nextLine().toUpperCase();

            try {
                return Priority.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("❌ Invalid priority");
            }
        }
    }

    // Get due_date input (LocalDate)
    public static LocalDate getDate(String label) {
        System.out.print(label + " (yyyy-MM-dd, optional) -> ");
        String input = scanner.nextLine();

        if (input.isEmpty()) {
            return null; // user skipped
        }

        return LocalDate.parse(input); // convert string to LocalDate
    }


    public static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print("➡️" + prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    // Read integer input with range
    public static int readInt(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Please enter a number between " + min + " and " + max);
        }
    }


    // Get boolean input (is_completed, deleted)
    public static boolean getBoolean(String label) {
        String input;
        do {
            ViewUtil.print(label + " (true/false)-> ", false);
            input = scanner.nextLine().trim();
        } while (!input.equalsIgnoreCase("true") && !input.equalsIgnoreCase("false"));
        return Boolean.parseBoolean(input);
    }

    // Optional: existing utilities
    public static BigDecimal getMoney(String label) {
        ViewUtil.print(label + "-> ", false);
        return scanner.nextBigDecimal();
    }

    public static Integer getInteger(String label) {
        do {
            ViewUtil.print(label + "-> ", false);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                ViewUtil.print(e.getMessage(), true);
            }
        } while(true);
    }

    public static Double getDouble(String label) {
        do {
            ViewUtil.print(label + "-> ", false);
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                ViewUtil.print(e.getMessage(), true);
            }
        } while(true);
    }
}
