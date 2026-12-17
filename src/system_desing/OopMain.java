package system_desing;

public class OopMain {
    public static void main(String[] args) {
        Book orwell = new Book("1984", "George Orwell", 12.50);
        Book tolkien = new Book("The Hobbit", "J. R. R. Tolkien", 14.00);
        Book austen = new Book("Pride and Prejudice", "Jane Austen", 10.00);
        Book shelley = new Book("Frankenstein", "Mary Shelley", 9.50);
        Book saintExupery = new Book("The Little Prince", "Antoine de Saint-Exupery", 11.00);

        Library firstLibrary = new Library("Central Library");
        firstLibrary.addBook(orwell);
        firstLibrary.addBook(tolkien);
        firstLibrary.addBook(austen);

        Library secondLibrary = new Library("University Library");
        secondLibrary.addBook(austen);
        secondLibrary.addBook(shelley);
        secondLibrary.addBook(saintExupery);

        firstLibrary.showBooks();
        secondLibrary.showBooks();

        Student[] students = {
            new Student("Ani", 101),
            new Student("Aram", 102),
            new Student("Mariam", 103),
            new Student("Narek", 104),
            new Student("Lilit", 105),
            new Student("Hayk", 106)
        };

        Course java = new Course("Java", 6);
        Course mathematics = new Course("Mathematics", 6);
        for (Student student : students) {
            student.enroll(java);
            student.enroll(mathematics);
        }

        System.out.println();
        java.showStudents();
        mathematics.showStudents();

        Employee firstEmployee = new Employee("Anna", 250000);
        Employee secondEmployee = new Employee("Levon");
        System.out.println();
        System.out.println("Employees");
        firstEmployee.showInfo();
        secondEmployee.showInfo();
    }
}
