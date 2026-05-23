package ru.diasoft.quiz.model;

import java.util.List;

public class Question {
    private final String text;
    private final List<AnswerOption> options;
    private final String correctAnswer;

    public Question(String text, List<AnswerOption> options, String correctAnswer) {
        this.text = text;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public String getText() {
        return text;
    }

    public List<AnswerOption> getOptions() {
        return options;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public boolean isMultipleChoice() {
        return options != null && !options.isEmpty();
    }
}