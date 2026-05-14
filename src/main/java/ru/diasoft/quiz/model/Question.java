package ru.diasoft.quiz.model;

import java.util.List;

public class Question {
    private final String text; 
    private final List<AnswerOption> options; 

    public Question(String text, List<AnswerOption> options) {
        this.text = text;
        this.options = options;
    }

    public String getText() {
        return text;
    }

    public List<AnswerOption> getOptions() {
        return options;
    }

    public boolean isMultipleChoice() {
        return options != null && !options.isEmpty();
    }
}