package org.example.session14_bai5.util;

import java.util.Scanner;

public class InputUtil {

    public static int readInt(Scanner scanner, String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số nguyên hợp lệ");
            }
        }
    }

    public static long readLong(Scanner scanner, String message) {
        while (true) {
            try {
                System.out.print(message);
                return Long.parseLong(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số hợp lệ");
            }
        }
    }

    public static double readDouble(Scanner scanner, String message) {
        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số hợp lệ");
            }
        }
    }
}