package ru.diasoft.quiz.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.diasoft.quiz.dao.QuestionDao;
import ru.diasoft.quiz.model.AnswerOption;
import ru.diasoft.quiz.model.Question;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class QuizServiceTest {

    @Mock
    private QuestionDao questionDao;

    @Test
    void shouldCreateQuizServiceWithQuestionDaoAndPassScore() {
        QuizService quizService = new QuizService(questionDao, 3);

        assertNotNull(quizService);
    }

    @Test
    void shouldHandleCaseInsensitiveAnswers() {
        List<AnswerOption> options = Arrays.asList(
                new AnswerOption("A", "Paris"),
                new AnswerOption("B", "London")
        );

        Question question = new Question("Capital?", options, "A");

        when(questionDao.findAll()).thenReturn(Collections.singletonList(question));

        String input = "John\nDoe\na\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        QuizService quizService = new QuizService(questionDao, 1);
        quizService.runQuiz();

        String output = outputStream.toString();
        assertTrue(output.contains("PASSED"));
        assertTrue(output.contains("Score: 1/1"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

    @Test
    void shouldDisplayQuestionNumbersAndText() {
        List<AnswerOption> options = Arrays.asList(
                new AnswerOption("A", "Option 1"),
                new AnswerOption("B", "Option 2")
        );

        Question question1 = new Question("First question?", options, "A");
        Question question2 = new Question("Second question?", options, "B");

        when(questionDao.findAll()).thenReturn(Arrays.asList(question1, question2));

        String input = "Test\nUser\nA\nB\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        QuizService quizService = new QuizService(questionDao, 1);
        quizService.runQuiz();

        String output = outputStream.toString();
        assertTrue(output.contains("1. First question?"));
        assertTrue(output.contains("2. Second question?"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

    @Test
    void shouldDisplayAnswerOptionsForMultipleChoice() {
        List<AnswerOption> options = Arrays.asList(
                new AnswerOption("A", "Option A"),
                new AnswerOption("B", "Option B"),
                new AnswerOption("C", "Option C")
        );

        Question question = new Question("Choose an option", options, "B");

        when(questionDao.findAll()).thenReturn(Collections.singletonList(question));

        String input = "Test\nUser\nB\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        QuizService quizService = new QuizService(questionDao, 1);
        quizService.runQuiz();

        String output = outputStream.toString();
        assertTrue(output.contains("A. Option A"));
        assertTrue(output.contains("B. Option B"));
        assertTrue(output.contains("C. Option C"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

    @Test
    void shouldNotDisplayOptionsForOpenQuestions() {
        Question openQuestion = new Question("What is the capital of France?", null, "Paris");

        when(questionDao.findAll()).thenReturn(Collections.singletonList(openQuestion));

        String input = "Test\nUser\nParis\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        QuizService quizService = new QuizService(questionDao, 1);
        quizService.runQuiz();

        String output = outputStream.toString();
        assertTrue(output.contains("What is the capital of France?"));
        assertFalse(output.contains("A."));
        assertFalse(output.contains("B."));
        assertTrue(output.contains("PASSED"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

    @Test
    void shouldHandleEmptyQuestionList() {
        when(questionDao.findAll()).thenReturn(Collections.emptyList());

        String input = "Test\nUser\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        QuizService quizService = new QuizService(questionDao, 0);
        quizService.runQuiz();

        String output = outputStream.toString();
        assertTrue(output.contains("Score: 0/0"));
        assertTrue(output.contains("PASSED"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

    @Test
    void shouldTrimUserAnswers() {
        List<AnswerOption> options = Arrays.asList(
                new AnswerOption("A", "Paris"),
                new AnswerOption("B", "London")
        );

        Question question = new Question("Capital?", options, "A");

        when(questionDao.findAll()).thenReturn(Collections.singletonList(question));

        String input = "John\nDoe\n  A  \n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        QuizService quizService = new QuizService(questionDao, 1);
        quizService.runQuiz();

        String output = outputStream.toString();
        assertTrue(output.contains("PASSED"));
        assertTrue(output.contains("Score: 1/1"));

        System.setIn(System.in);
        System.setOut(System.out);
    }
}
