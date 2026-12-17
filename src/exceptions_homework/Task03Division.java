package exceptions_homework;

import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Task03Division {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(Locale.US)) {
            System.out.print("Enter two numbers: ");
            double first = input.nextDouble();
            double second = input.nextDouble();

            if (second == 0) {
                throw new ArithmeticException("Cannot divide by zero.");
            }

            System.out.println("Result: " + (first / second));
        } catch (ArithmeticException exception) {
            System.out.println(exception.getMessage());
        } catch (NoSuchElementException exception) {
            System.out.println("Enter two valid numbers.");
        }
    }
}
