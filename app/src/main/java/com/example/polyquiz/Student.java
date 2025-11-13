package com.example.polyquiz;

public class Student {
    private String name;
    private String rollNo;
    private String branch;
    private int score;

    // Getters (JSON parsing ke liye)
    public String getName() { return name; }
    public String getRollNo() { return rollNo; }
    public String getBranch() { return branch; }
    public int getScore() { return score; }
}
