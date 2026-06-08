package ru.diasoft.quiz;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import ru.diasoft.quiz.service.QuizService;

@SpringBootApplication
public class QuizApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(QuizApplication.class, args);
        context.getBean(QuizService.class).runQuiz();
    }
}
