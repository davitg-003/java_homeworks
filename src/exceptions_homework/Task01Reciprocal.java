package exceptions_homework;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Task01Reciprocal {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            int number = input.nextInt();

            if (number == 0) {
                throw new ArithmeticException("Zero has no reciprocal.");
            }

            System.out.println("Reciprocal: " + (1.0 / number));
        } catch (ArithmeticException exception) {
            System.out.println(exception.getMessage());
        } catch (NoSuchElementException exception) {
            System.out.println("Enter a valid integer.");
        }
    }
}
