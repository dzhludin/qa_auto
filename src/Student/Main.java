package Student;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Set<Student> students = new HashSet<>();

        students.add(new Student("Дмитрий", "A1", 1,
                Arrays.asList(5, 4, 5, 5)));

        students.add(new Student("Алексей", "A1", 1,
                Arrays.asList(2, 3, 2, 3)));

        students.add(new Student("Анна", "B2", 2,
                Arrays.asList(4, 4, 5, 5)));

        students.add(new Student("Мария", "B2", 2,
                Arrays.asList(3, 3, 3, 3)));

        System.out.println("Исходный список:");
        students.forEach(System.out::println);

        removeBadStudents(students);

        promoteStudents(students);

        System.out.println("\nПосле удаления и перевода:");
        students.forEach(System.out::println);

        System.out.println("\nСтуденты 3 курса:");
        printStudents(students, 3);
    }

    public static void removeBadStudents(Set<Student> students) {
        students.removeIf(student -> student.getAverageGrade() < 3);
    }

    public static void promoteStudents(Set<Student> students) {

        for (Student student : students) {
            if (student.getAverageGrade() >= 3) {
                student.setCourse(student.getCourse() + 1);
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {

        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }
}