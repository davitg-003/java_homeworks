package system_desing;

import java.util.Arrays;
import java.util.Objects;

public class Library {
    protected String libraryName;
    private Book[] books = new Book[0];

    public Library(String libraryName) {
        this.libraryName = libraryName;
    }

    public void addBook(Book book) {
        Objects.requireNonNull(book, "book");
        books = Arrays.copyOf(books, books.length + 1);
        books[books.length - 1] = book;
    }

    void showBooks() {
        System.out.println(libraryName);
        for (Book book : books) {
            System.out.printf("  %s by %s (%.2f)%n",
                    book.getTitle(), book.getAuthor(), book.getPrice());
        }
    }
}
