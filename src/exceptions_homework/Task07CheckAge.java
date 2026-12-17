package exceptions_homework;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Task07CheckAge {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter your age: ");
            int age = input.nextInt();

            if (age < 0 || age > 120) {
                throw new IllegalArgumentException("Age must be between 0 and 120.");
            }

            System.out.println("Valid age: " + age);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        } catch (NoSuchElementException exception) {
            System.out.println("Age must be an integer.");
        }
    }
}
