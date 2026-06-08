package ru.diasoft.quiz.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.MessageSource;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import ru.diasoft.quiz.model.AnswerOption;
import ru.diasoft.quiz.model.Question;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CsvQuestionDaoTest {

    @Mock
    private MessageSource messageSource;

    private Locale locale;

    @BeforeEach
    void setUp() {
        locale = Locale.ENGLISH;
        lenient().when(messageSource.getMessage(eq("quiz.test.question.1"), isNull(), any(Locale.class)))
                .thenReturn("What is the capital of Germany?");
        lenient().when(messageSource.getMessage(eq("quiz.test.question.2"), isNull(), any(Locale.class)))
                .thenReturn("How much is 3 + 5?");
        lenient().when(messageSource.getMessage(eq("quiz.test.question.3"), isNull(), any(Locale.class)))
                .thenReturn("What color is the sky?");
        lenient().when(messageSource.getMessage(eq("quiz.test.question.open"), isNull(), any(Locale.class)))
                .thenReturn("What is the capital of France?");
        lenient().when(messageSource.getMessage(eq("quiz.test.question.simple"), isNull(), any(Locale.class)))
                .thenReturn("Question 1");
        lenient().when(messageSource.getMessage(eq("Question 1"), isNull(), any(Locale.class)))
                .thenReturn("Question 1");
        lenient().when(messageSource.getMessage(eq("Question 2"), isNull(), any(Locale.class)))
                .thenReturn("Question 2");
        lenient().when(messageSource.getMessage(eq("Test question"), isNull(), any(Locale.class)))
                .thenReturn("Test question");
        lenient().when(messageSource.getMessage(eq("Question text"), isNull(), any(Locale.class)))
                .thenReturn("Question text");
    }

    @Test
    void shouldLoadCorrectNumberOfQuestions() {
        CsvQuestionDao dao = new CsvQuestionDao(new ClassPathResource("test-questions.csv"),
                messageSource, locale);
        List<Question> questions = dao.findAll();
        assertEquals(3, questions.size());
    }

    @Test
    void shouldParseQuestionText() {
        CsvQuestionDao dao = new CsvQuestionDao(new ClassPathResource("test-questions.csv"),
                messageSource, locale);
        List<Question> questions = dao.findAll();
        assertEquals("What is the capital of Germany?", questions.get(0).getText());
    }

    @Test
    void shouldParseCorrectAnswer() {
        CsvQuestionDao dao = new CsvQuestionDao(new ClassPathResource("test-questions.csv"),
                messageSource, locale);
        List<Question> questions = dao.findAll();
        assertEquals("B", questions.get(0).getCorrectAnswer());
        assertEquals("C", questions.get(1).getCorrectAnswer());
        assertEquals("C", questions.get(2).getCorrectAnswer());
    }

    @Test
    void shouldParseAnswerOptions() {
        CsvQuestionDao dao = new CsvQuestionDao(new ClassPathResource("test-questions.csv"),
                messageSource, locale);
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
        CsvQuestionDao dao = new CsvQuestionDao(resource, messageSource, locale);

        List<Question> questions = dao.findAll();

        assertEquals(2, questions.size());
        assertEquals("Question 1", questions.get(0).getText());
        assertEquals("Question 2", questions.get(1).getText());
    }

    @Test
    void shouldHandleQuestionWithoutOptions() {
        String csv = "quiz.test.question.open;Paris\n";
        Resource resource = new ByteArrayResource(csv.getBytes(StandardCharsets.UTF_8));
        CsvQuestionDao dao = new CsvQuestionDao(resource, messageSource, locale);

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
        CsvQuestionDao dao = new CsvQuestionDao(resource, messageSource, locale);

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
        CsvQuestionDao dao = new CsvQuestionDao(resource, messageSource, locale);

        List<Question> questions = dao.findAll();

        assertEquals(1, questions.size());
        Question question = questions.get(0);

        assertEquals(2, question.getOptions().size());
        AnswerOption firstOption = question.getOptions().get(0);
        assertEquals("A", firstOption.getLetter());
        assertEquals("Answer with: colon", firstOption.getText());
    }
}