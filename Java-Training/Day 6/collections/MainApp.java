package streamapp;

import java.util.*;
import java.util.stream.*;
import java.time.*;

public class MainApp {

    public static void main(String[] args) {

        List<StudentData> studentList = Arrays.asList(
            new StudentData(101, "Ananya", 88),
            new StudentData(102, "Rohit", 76),
            new StudentData(103, "Megha", 91)
        );

        System.out.println("=== Student Records ===");
        studentList.forEach(s -> System.out.println(s));

        // Sort by marks (ascending)
        System.out.println("\nMarks Ascending:");
        studentList.stream()
                .sorted(Comparator.comparingInt(StudentData::getScore))
                .forEach(s -> System.out.println(s));

        // Sort by marks (descending)
        System.out.println("\nMarks Descending:");
        studentList.stream()
                .sorted(Comparator.comparingInt(StudentData::getScore).reversed())
                .forEach(System.out::println);

        // Filter students with marks above 80
        System.out.println("\nStudents scoring above 80:");
        studentList.stream()
                .filter(stu -> stu.getScore() > 80)
                .forEach(System.out::println);

        // Find any student above 80
        Optional<StudentData> highScorer =
                studentList.stream()
                        .filter(stu -> stu.getScore() > 80)
                        .findAny();

        if (highScorer.isPresent()) {
            System.out.println("\nHigh Scorer: " + highScorer.get());
        }

        // Date & Time
        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();

        System.out.println("\nToday's Date: " + today);
        System.out.println("Current Time: " + now);
    }
}