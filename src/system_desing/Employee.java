package system_desing;

public class Employee {
    private final String name;
    private final double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public Employee(String name) {
        this(name, 0.0);
    }

    public void showInfo() {
        System.out.printf("  %s, salary: %.2f%n", name, salary);
    }
}
