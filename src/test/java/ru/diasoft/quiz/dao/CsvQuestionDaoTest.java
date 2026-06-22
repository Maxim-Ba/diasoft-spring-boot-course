package ru.diasoft.quiz.dao;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.diasoft.quiz.model.Question;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CsvQuestionDaoTest {

    @Autowired
    private QuestionDao questionDao;

    @Test
    void shouldLoadCorrectNumberOfQuestions() {
        List<Question> questions = questionDao.findAll();
        assertEquals(3, questions.size());
    }

    @Test
    void shouldParseQuestionText() {
        List<Question> questions = questionDao.findAll();
        assertEquals("What is the capital of Germany?", questions.get(0).getText());
    }

    @Test
    void shouldParseCorrectAnswer() {
        List<Question> questions = questionDao.findAll();
        assertEquals("B", questions.get(0).getCorrectAnswer());
        assertEquals("C", questions.get(1).getCorrectAnswer());
        assertEquals("C", questions.get(2).getCorrectAnswer());
    }

    @Test
    void shouldParseAnswerOptions() {
        List<Question> questions = questionDao.findAll();
        Question first = questions.get(0);
        assertTrue(first.isMultipleChoice());
        assertEquals(4, first.getOptions().size());
        assertEquals("Berlin", first.getOptions().get(1).getText());
    }
}