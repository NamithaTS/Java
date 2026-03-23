import java.util.*;

public class StudentCompare {

    public static void main(String[] args) {

        List<Student> studentList = new ArrayList<>();

        studentList.add(new Student(1, "Ananya", 88));
        studentList.add(new Student(2, "Rohit", 76));
        studentList.add(new Student(3, "Megha", 91));

        // Comparator for marks
        Comparator<Student> marksComparator = (s1, s2) -> {
            return Integer.compare(s1.getMarks(), s2.getMarks());
        };

        Collections.sort(studentList, marksComparator);

        System.out.println("Students sorted by marks:");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }
}