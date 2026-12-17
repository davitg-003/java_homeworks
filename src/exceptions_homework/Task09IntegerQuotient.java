package exceptions_homework;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Task09IntegerQuotient {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter two integers: ");
            int first = input.nextInt();
            int second = input.nextInt();

            if (second <= 0) {
                throw new IllegalArgumentException("The second integer must be positive.");
            }

            System.out.println("Quotient: " + (first / second));
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        } catch (NoSuchElementException exception) {
            System.out.println("Enter two valid integers.");
        }
    }
}
