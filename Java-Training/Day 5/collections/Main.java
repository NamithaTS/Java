package studentmgmt;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<StudentRecord> list = new ArrayList<>();

        list.add(new StudentRecord(101, "Ananya", 88));
        list.add(new StudentRecord(102, "Rohit", 76));
        list.add(new StudentRecord(103, "Megha", 91));

        System.out.println("=== Initial Student List ===");
        printData(list);

        // Sort by marks (ascending)
        Collections.sort(list, Comparator.comparingInt(StudentRecord::getScore));
        System.out.println("\nSorted by Marks (Low to High):");
        printData(list);

        // Sort by marks (descending)
        Collections.sort(list, Comparator.comparingInt(StudentRecord::getScore).reversed());
        System.out.println("\nSorted by Marks (High to Low):");
        printData(list);

        // Sort by name
        Collections.sort(list, Comparator.comparing(StudentRecord::getStudentName));
        System.out.println("\nSorted by Name:");
        printData(list);
    }

    public static void printData(List<StudentRecord> data) {
        for (StudentRecord s : data) {
            System.out.println(s);
        }
    }
}