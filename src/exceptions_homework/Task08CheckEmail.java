package exceptions_homework;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Task08CheckEmail {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter an email address: ");
            String email = input.nextLine().trim();

            if (!email.matches("[A-Za-z0-9_+%-]+(\\.[A-Za-z0-9_+%-]+)*@[A-Za-z0-9]+(-[A-Za-z0-9]+)*(\\.[A-Za-z0-9]+(-[A-Za-z0-9]+)*)*\\.[A-Za-z]{2,}")) {
                throw new IllegalArgumentException("Invalid email address.");
            }

            System.out.println("Valid email address.");
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.out.println("Invalid email address.");
        }
    }
}
