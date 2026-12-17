package exceptions_homework;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Task05SquareRoot {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            int number = input.nextInt();

            if (number < 0) {
                throw new IllegalArgumentException("Negative number");
            }

            System.out.println("Square root: " + Math.sqrt(number));
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.out.println("Invalid number");
        } finally {
            System.out.println("Good bye");
        }
    }
}
