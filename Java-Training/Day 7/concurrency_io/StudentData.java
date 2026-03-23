package io_concurrency;

import java.io.Serializable;

public class StudentData implements Serializable {

    private static final long serialVersionUID = 101L;

    private String studentName;
    private int score;

    public StudentData(String studentName, int score) {
        this.studentName = studentName;
        this.score = score;
    }

    @Override
    public String toString() {
        return "Name: " + studentName + ", Marks: " + score;
    }
}