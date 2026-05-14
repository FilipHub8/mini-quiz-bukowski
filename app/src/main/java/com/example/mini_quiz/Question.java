package com.example.mini_quiz;

public class Question {
    public String questionText;
    public String optionA;
    public String optionB;
    public String optionC;
    public String correctAnswer;

    public Question(String q, String a, String b, String c, String correct) {
        this.questionText = q;
        this.optionA = a;
        this.optionB = b;
        this.optionC = c;
        this.correctAnswer = correct;
    }
}