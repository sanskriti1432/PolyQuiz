package com.example.polyquiz;

import java.util.List;

public class Question {
    private String branch;
    private String question;
    private List<String> options;
    private String answer;

    // Getters (JSON parsing ke liye)
    public String getBranch() { return branch; }
    public String getQuestion() { return question; }
    public List<String> getOptions() { return options; }
    public String getAnswer() { return answer; }
}
