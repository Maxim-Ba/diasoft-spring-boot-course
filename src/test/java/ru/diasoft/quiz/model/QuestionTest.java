package ru.diasoft.quiz.model;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class QuestionTest {

    @Test
    void shouldCreateQuestionWithAllFields() {
        List<AnswerOption> options = Arrays.asList(
                new AnswerOption("A", "Paris"),
                new AnswerOption("B", "London")
        );
        Question question = new Question("What is the capital?", options, "A");

        assertEquals("What is the capital?", question.getText());
        assertEquals(2, question.getOptions().size());
        assertEquals("A", question.getCorrectAnswer());
    }

    @Test
    void shouldReturnTrueForMultipleChoiceWhenOptionsExist() {
        List<AnswerOption> options = Arrays.asList(
                new AnswerOption("A", "Answer 1"),
                new AnswerOption("B", "Answer 2")
        );
        Question question = new Question("Question text", options, "A");

        assertTrue(question.isMultipleChoice());
    }

    @Test
    void shouldReturnFalseForMultipleChoiceWhenOptionsAreNull() {
        Question question = new Question("Question text", null, "A");

        assertFalse(question.isMultipleChoice());
    }

    @Test
    void shouldReturnFalseForMultipleChoiceWhenOptionsAreEmpty() {
        Question question = new Question("Question text", Collections.emptyList(), "A");

        assertFalse(question.isMultipleChoice());
    }

    @Test
    void shouldGetCorrectAnswerForMultipleChoice() {
        List<AnswerOption> options = Arrays.asList(
                new AnswerOption("A", "Paris"),
                new AnswerOption("B", "London"),
                new AnswerOption("C", "Berlin")
        );
        Question question = new Question("What is the capital of France?", options, "A");

        assertEquals("A", question.getCorrectAnswer());
    }

    @Test
    void shouldGetCorrectAnswerForOpenQuestion() {
        Question question = new Question("Name the capital of France", null, "Paris");

        assertEquals("Paris", question.getCorrectAnswer());
    }

    @Test
    void shouldReturnCorrectOptions() {
        List<AnswerOption> options = Arrays.asList(
                new AnswerOption("A", "Option 1"),
                new AnswerOption("B", "Option 2"),
                new AnswerOption("C", "Option 3")
        );
        Question question = new Question("Test question", options, "B");

        assertEquals(3, question.getOptions().size());
        assertEquals("Option 1", question.getOptions().get(0).getText());
        assertEquals("Option 2", question.getOptions().get(1).getText());
        assertEquals("Option 3", question.getOptions().get(2).getText());
    }
}
