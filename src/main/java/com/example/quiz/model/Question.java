package com.example.quiz.model;

import java.util.List;

public class Question {
    private String text; // текст вопроса
    private List<AnswerOption> options; // варианты ответов (для выбора)
    // можно добавить поле AnswerType, но для простоты – null для свободного ответа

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