package ru.diasoft.quiz;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.diasoft.quiz.config.AppConfig;
import ru.diasoft.quiz.service.QuizService;

public class Main {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class)) {
            QuizService quizService = context.getBean(QuizService.class);
            quizService.printAllQuestions(System.out);
        }
    }
}
