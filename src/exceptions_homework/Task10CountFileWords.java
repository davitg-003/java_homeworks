package exceptions_homework;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Task10CountFileWords {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a file name: ");
            String fileName = input.nextLine();
            String contents = Files.readString(Path.of(fileName));

            int count = 0;
            try (Scanner words = new Scanner(contents)) {
                while (words.hasNext()) {
                    words.next();
                    count++;
                }
            }

            System.out.println("Word count: " + count);
        } catch (IOException | IllegalArgumentException | NoSuchElementException exception) {
            System.out.println("The file could not be opened.");
        }
    }
}
