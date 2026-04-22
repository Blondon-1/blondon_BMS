package BusManagementSystem;

import java.util.Scanner;
import java.util.regex.Pattern;

public class InputValidator {
    private static final Scanner scanner = new Scanner(System.in);

    public static String readString(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Error: Input cannot be empty. Please try again.");
            } else {
                return input;
            }
        }
    }

    public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value < 0) {
                    System.out.println("Error: Negative values are not allowed. Please enter a positive number.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number format. Please enter an integer.");
            }
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (value < 0) {
                    System.out.println("Error: Negative values are not allowed. Please enter a positive number.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number format. Please enter a numeric value.");
            }
        }
    }

    public static String readEmail(String prompt) {
        String emailPattern = "^[A-Za-z0-9+_.-]+@(.+)$";
        while (true) {
            String input = readString(prompt);
            if (Pattern.compile(emailPattern).matcher(input).matches()) {
                return input;
            } else {
                System.out.println("Error: Invalid email format (e.g., example@mail.com).");
            }
        }
    }

    public static String readPhoneNumber(String prompt) {
        // Simple pattern for phone: 10-15 digits
        String phonePattern = "^[0-9]{10,15}$";
        while (true) {
            String input = readString(prompt);
            if (Pattern.compile(phonePattern).matcher(input).matches()) {
                return input;
            } else {
                System.out.println("Error: Invalid phone number format (10-15 digits required).");
            }
        }
    }

    public static String readID(String prompt, String prefix) {
        while (true) {
            String input = readString(prompt);
            if (input.startsWith(prefix)) {
                return input;
            } else {
                System.out.println("Error: Invalid ID format. Must start with '" + prefix + "'.");
            }
        }
    }
}
