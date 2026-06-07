package ru.diasoft.quiz.shell;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import ru.diasoft.quiz.service.QuizService;

import static org.mockito.Mockito.verify;

@SpringBootTest
class QuizCommandsTest {

    @MockBean
    private QuizService quizService;

    @Autowired
    private QuizCommands quizCommands;

    @Test
    void shouldDelegateToQuizService() {
        quizCommands.start();

        verify(quizService).runQuiz();
    }
}
