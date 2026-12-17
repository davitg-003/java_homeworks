package system_desing;

public class Course {
    private final String courseName;
    private final int capacity;
    private final Student[] students;
    private int studentCount;

    public Course(String courseName, int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Course capacity cannot be negative.");
        }
        this.courseName = courseName;
        this.capacity = capacity;
        students = new Student[capacity];
    }

    boolean addStudent(Student student) {
        if (studentCount == capacity) {
            return false;
        }
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == student.getId()) {
                return false;
            }
        }
        students[studentCount] = student;
        studentCount++;
        return true;
    }

    public void showStudents() {
        System.out.println(courseName);
        for (int i = 0; i < studentCount; i++) {
            Student student = students[i];
            System.out.printf("  %d - %s%n", student.getId(), student.getName());
        }
    }
}
