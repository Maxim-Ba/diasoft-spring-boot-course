package ru.diasoft.quiz.shell;

import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import ru.diasoft.quiz.service.QuizService;

@ShellComponent
public class QuizCommands {

    private final QuizService quizService;

    public QuizCommands(QuizService quizService) {
        this.quizService = quizService;
    }

    @ShellMethod(value = "Run the quiz", group = "Quiz")
    public void start() {
        quizService.runQuiz();
    }
}
