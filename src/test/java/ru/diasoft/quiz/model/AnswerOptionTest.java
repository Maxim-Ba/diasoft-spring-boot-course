package ru.diasoft.quiz.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AnswerOptionTest {

    @Test
    void shouldCreateAnswerOptionWithLetterAndText() {
        AnswerOption option = new AnswerOption("A", "Paris");

        assertEquals("A", option.getLetter());
        assertEquals("Paris", option.getText());
    }

    @Test
    void shouldFormatToStringCorrectly() {
        AnswerOption option = new AnswerOption("B", "London");

        assertEquals("B. London", option.toString());
    }

    @Test
    void shouldHandleMultiCharacterLetter() {
        AnswerOption option = new AnswerOption("AA", "Test Answer");

        assertEquals("AA", option.getLetter());
        assertEquals("AA. Test Answer", option.toString());
    }

    @Test
    void shouldHandleLongAnswerText() {
        String longText = "This is a very long answer text that might contain multiple words and sentences.";
        AnswerOption option = new AnswerOption("C", longText);

        assertEquals("C", option.getLetter());
        assertEquals(longText, option.getText());
        assertEquals("C. " + longText, option.toString());
    }

    @Test
    void shouldHandleAnswerWithSpecialCharacters() {
        AnswerOption option = new AnswerOption("D", "Answer with symbols: @#$%");

        assertEquals("D", option.getLetter());
        assertEquals("Answer with symbols: @#$%", option.getText());
    }

    @Test
    void shouldHandleEmptyText() {
        AnswerOption option = new AnswerOption("E", "");

        assertEquals("E", option.getLetter());
        assertEquals("", option.getText());
        assertEquals("E. ", option.toString());
    }
}
