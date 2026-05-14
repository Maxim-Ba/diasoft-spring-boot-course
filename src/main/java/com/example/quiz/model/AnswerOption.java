package com.example.quiz.model;

public class AnswerOption {
    private String letter; // A, B, C...
    private String text;

    public AnswerOption(String letter, String text) {
        this.letter = letter;
        this.text = text;
    }

    public String getLetter() {
        return letter;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        return letter + ". " + text;
    }
}