package ru.diasoft.quiz.shell;

import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import ru.diasoft.quiz.service.QuizRunner;

@ShellComponent
public class QuizCommands {

    private final QuizRunner quizRunner;

    public QuizCommands(QuizRunner quizRunner) {
        this.quizRunner = quizRunner;
    }

    @ShellMethod(value = "Run the quiz", group = "Quiz")
    public void start() {
        quizRunner.runQuiz();
    }
}
