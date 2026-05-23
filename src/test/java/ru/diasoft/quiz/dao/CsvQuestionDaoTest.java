package ru.diasoft.quiz.dao;

import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;
import ru.diasoft.quiz.model.Question;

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
}