package exceptions_homework;

import java.util.Locale;
import java.util.Scanner;

public class Task11StringOperations {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String text = input.hasNextLine() ? input.nextLine() : null;
            printStringOperations(text);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private static void printStringOperations(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Enter a non-empty string.");
        }

        String uppercase = text.toUpperCase(Locale.ROOT);
        String reversed = new StringBuilder(text).reverse().toString();
        int vowels = 0;
        for (int i = 0; i < uppercase.length(); i++) {
            if ("AEIOU".indexOf(uppercase.charAt(i)) >= 0) {
                vowels++;
            }
        }

        System.out.println("Uppercase: " + uppercase);
        System.out.println("Reversed: " + reversed);
        System.out.println("Vowels: " + vowels);
    }
}
