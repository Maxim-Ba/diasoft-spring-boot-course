package ru.diasoft.quiz.model;

public class AnswerOption {
    private final String letter;
    private final String text;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AnswerOption that = (AnswerOption) o;
        return letter.equals(that.letter) && text.equals(that.text);
    }

    @Override
    public int hashCode() {
        int result = letter.hashCode();
        // 31 - простое число, дает хорошее распределение и быстро вычисляется
        result = 31 * result + text.hashCode();
        return result;
    }
}