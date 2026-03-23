package streamapp;

public class StudentData {

    private int studentId;
    private String studentName;
    private int score;

    public StudentData(int studentId, String studentName, int score) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.score = score;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public int getScore() {
        return score;
    }

    @Override
    public String toString() {
        return "ID: " + studentId + ", Name: " + studentName + ", Marks: " + score;
    }
}