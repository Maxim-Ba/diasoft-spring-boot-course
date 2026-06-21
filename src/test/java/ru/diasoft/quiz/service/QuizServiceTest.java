package ru.diasoft.quiz.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.MessageSource;
import ru.diasoft.quiz.dao.QuestionDao;
import ru.diasoft.quiz.model.AnswerOption;
import ru.diasoft.quiz.model.Question;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class QuizServiceTest {

    @Mock
    private QuestionDao questionDao;

    @Mock
    private MessageSource messageSource;

    @Mock
    private IOService ioService;

    private final Locale locale = Locale.ENGLISH;
    private final int passScore = 3;

    @Test
    void shouldCreateQuizServiceWithQuestionDaoAndPassScore() {
        QuizRunner quizRunner = new QuizService(questionDao, passScore, messageSource, locale, ioService);

        assertNotNull(quizRunner);
    }

    @Test
    void shouldHandleCaseInsensitiveAnswers() {
        List<AnswerOption> options = Arrays.asList(
                new AnswerOption("A", "Paris"),
                new AnswerOption("B", "London")
        );

        Question question = new Question("Capital?", options, "A");

        when(questionDao.findAll()).thenReturn(Collections.singletonList(question));
        when(ioService.readLine()).thenReturn("John", "Doe", "a");
        when(messageSource.getMessage("quiz.prompt.firstname", null, locale)).thenReturn("First name: ");
        when(messageSource.getMessage("quiz.prompt.lastname", null, locale)).thenReturn("Last name: ");
        when(messageSource.getMessage("quiz.prompt.answer", null, locale)).thenReturn("Your answer: ");
        when(messageSource.getMessage("quiz.result.passed", null, locale)).thenReturn("Passed");
        when(messageSource.getMessage("quiz.result.summary", any(), eq(locale)))
                .thenReturn("John Doe scored 1/1. Passed");

        QuizRunner quizRunner = new QuizService(questionDao, 1, messageSource, locale, ioService);
        quizRunner.runQuiz();

        verify(ioService, times(3)).readLine();
        verify(ioService, atLeastOnce()).printf(anyString(), any());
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
        when(ioService.readLine()).thenReturn("Test", "User", "A", "B");
        when(messageSource.getMessage(anyString(), any(), eq(locale))).thenReturn("");

        QuizRunner quizRunner = new QuizService(questionDao, 1, messageSource, locale, ioService);
        quizRunner.runQuiz();

        verify(ioService).printf("%n%d. %s%n", 1, "First question?");
        verify(ioService).printf("%n%d. %s%n", 2, "Second question?");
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
        when(ioService.readLine()).thenReturn("Test", "User", "B");
        when(messageSource.getMessage(anyString(), any(), eq(locale))).thenReturn("");

        QuizRunner quizRunner = new QuizService(questionDao, 1, messageSource, locale, ioService);
        quizRunner.runQuiz();

        verify(ioService).printf("   %s%n", new AnswerOption("A", "Option A"));
        verify(ioService).printf("   %s%n", new AnswerOption("B", "Option B"));
        verify(ioService).printf("   %s%n", new AnswerOption("C", "Option C"));
    }

    @Test
    void shouldNotDisplayOptionsForOpenQuestions() {
        Question openQuestion = new Question("What is the capital of France?", null, "Paris");

        when(questionDao.findAll()).thenReturn(Collections.singletonList(openQuestion));
        when(ioService.readLine()).thenReturn("Test", "User", "Paris");
        when(messageSource.getMessage(anyString(), any(), eq(locale))).thenReturn("");

        QuizRunner quizRunner = new QuizService(questionDao, 1, messageSource, locale, ioService);
        quizRunner.runQuiz();

        verify(ioService).printf("%n%d. %s%n", 1, "What is the capital of France?");
        verify(ioService, never()).printf(eq("   %s%n"), any(AnswerOption.class));
    }

    @Test
    void shouldHandleEmptyQuestionList() {
        when(questionDao.findAll()).thenReturn(Collections.emptyList());
        when(ioService.readLine()).thenReturn("Test", "User");
        when(messageSource.getMessage("quiz.result.passed", null, locale)).thenReturn("Passed");
        when(messageSource.getMessage(anyString(), any(), eq(locale))).thenReturn("");

        QuizRunner quizRunner = new QuizService(questionDao, 0, messageSource, locale, ioService);
        quizRunner.runQuiz();

        verify(ioService, times(2)).readLine();
        verify(messageSource).getMessage("quiz.result.passed", null, locale);
    }

    @Test
    void shouldTrimUserAnswers() {
        List<AnswerOption> options = Arrays.asList(
                new AnswerOption("A", "Paris"),
                new AnswerOption("B", "London")
        );

        Question question = new Question("Capital?", options, "A");

        when(questionDao.findAll()).thenReturn(Collections.singletonList(question));
        when(ioService.readLine()).thenReturn("John", "Doe", "  A  ");
        when(messageSource.getMessage("quiz.result.passed", null, locale)).thenReturn("Passed");
        when(messageSource.getMessage(anyString(), any(), eq(locale))).thenReturn("");

        QuizRunner quizRunner = new QuizService(questionDao, 1, messageSource, locale, ioService);
        quizRunner.runQuiz();

        verify(ioService, times(3)).readLine();
        verify(messageSource).getMessage("quiz.result.passed", null, locale);
    }
}
