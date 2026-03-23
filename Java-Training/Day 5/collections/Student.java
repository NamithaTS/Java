package studentmgmt;

public class Student {

    private int rollNumber;
    private String studentName;
    private int score;

    public StudentRecord(int rollNumber, String studentName, int score) {
        this.rollNumber = rollNumber;
        this.studentName = studentName;
        this.score = score;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public int getScore() {
        return score;
    }

    @Override
    public String toString() {
        return "Roll: " + rollNumber + ", Name: " + studentName + ", Marks: " + score;
    }
}