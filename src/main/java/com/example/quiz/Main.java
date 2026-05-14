package com.example.quiz;

import com.example.quiz.service.QuizService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("spring-context.xml")) {
            QuizService quizService = context.getBean(QuizService.class);
            quizService.printAllQuestions(System.out);
        }
    }
}