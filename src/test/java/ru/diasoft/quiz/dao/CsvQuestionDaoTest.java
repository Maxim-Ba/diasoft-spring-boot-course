package ru.diasoft.quiz.dao;

import org.junit.jupiter.api.Test;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import ru.diasoft.quiz.model.AnswerOption;
import ru.diasoft.quiz.model.Question;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CsvQuestionDaoTest {

    @Test
    void shouldLoadCorrectNumberOfQuestions() {
        CsvQuestionDao dao = new CsvQuestionDao(new ClassPathResource("test-questions.csv"));
        List<Question> questions = dao.findAll();
        assertEquals(3, questions.size());
    }

    @Test
    void shouldParseQuestionText() {
        CsvQuestionDao dao = new CsvQuestionDao(new ClassPathResource("test-questions.csv"));
        List<Question> questions = dao.findAll();
        assertEquals("What is the capital of Germany?", questions.get(0).getText());
    }

    @Test
    void shouldParseCorrectAnswer() {
        CsvQuestionDao dao = new CsvQuestionDao(new ClassPathResource("test-questions.csv"));
        List<Question> questions = dao.findAll();
        assertEquals("B", questions.get(0).getCorrectAnswer());
        assertEquals("C", questions.get(1).getCorrectAnswer());
        assertEquals("C", questions.get(2).getCorrectAnswer());
    }

    @Test
    void shouldParseAnswerOptions() {
        CsvQuestionDao dao = new CsvQuestionDao(new ClassPathResource("test-questions.csv"));
        List<Question> questions = dao.findAll();
        Question first = questions.get(0);
        assertTrue(first.isMultipleChoice());
        assertEquals(4, first.getOptions().size());
        assertEquals("Berlin", first.getOptions().get(1).getText());
    }

    @Test
    void shouldSkipEmptyLines() {
        String csv = "Question 1;A:Answer A;B:Answer B;A\n\n\nQuestion 2;A:Answer A;B:Answer B;B\n";
        Resource resource = new ByteArrayResource(csv.getBytes(StandardCharsets.UTF_8));
        CsvQuestionDao dao = new CsvQuestionDao(resource);

        List<Question> questions = dao.findAll();

        assertEquals(2, questions.size());
        assertEquals("Question 1", questions.get(0).getText());
        assertEquals("Question 2", questions.get(1).getText());
    }

    @Test
    void shouldHandleQuestionWithoutOptions() {
        String csv = "What is the capital of France?;Paris\n";
        Resource resource = new ByteArrayResource(csv.getBytes(StandardCharsets.UTF_8));
        CsvQuestionDao dao = new CsvQuestionDao(resource);

        List<Question> questions = dao.findAll();

        assertEquals(1, questions.size());
        Question question = questions.get(0);
        assertEquals("What is the capital of France?", question.getText());
        assertEquals("Paris", question.getCorrectAnswer());
        assertFalse(question.isMultipleChoice());
    }

    @Test
    void shouldParseMultipleOptionsCorrectly() {
        String csv = "Test question;A:Option 1;B:Option 2;C:Option 3;D:Option 4;B\n";
        Resource resource = new ByteArrayResource(csv.getBytes(StandardCharsets.UTF_8));
        CsvQuestionDao dao = new CsvQuestionDao(resource);

        List<Question> questions = dao.findAll();

        assertEquals(1, questions.size());
        Question question = questions.get(0);
        assertEquals(4, question.getOptions().size());
        assertEquals("A", question.getOptions().get(0).getLetter());
        assertEquals("Option 1", question.getOptions().get(0).getText());
        assertEquals("B", question.getCorrectAnswer());
    }

    @Test
    void shouldHandleAnswerOptionsWithColonInText() {
        String csv = "Question text;A:Answer with: colon;B:Normal answer;A\n";
        Resource resource = new ByteArrayResource(csv.getBytes(StandardCharsets.UTF_8));
        CsvQuestionDao dao = new CsvQuestionDao(resource);

        List<Question> questions = dao.findAll();

        assertEquals(1, questions.size());
        Question question = questions.get(0);

        assertEquals(2, question.getOptions().size());
        AnswerOption firstOption = question.getOptions().get(0);
        assertEquals("A", firstOption.getLetter());
        assertEquals("Answer with: colon", firstOption.getText());
    }
}