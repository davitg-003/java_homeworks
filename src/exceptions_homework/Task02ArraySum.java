package exceptions_homework;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Task02ArraySum {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the number of elements: ");
            int size = input.nextInt();

            if (size < 0) {
                throw new IllegalArgumentException("Array size cannot be negative.");
            }

            System.out.println("Enter " + size + " integers:");
            int[] numbers = new int[size];
            for (int i = 0; i < numbers.length; i++) {
                numbers[i] = input.nextInt();
            }

            long sum = 0;
            for (int number : numbers) {
                sum += number;
            }

            System.out.println("Sum: " + sum);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        } catch (NoSuchElementException exception) {
            System.out.println("Only integers are allowed.");
        }
    }
}
