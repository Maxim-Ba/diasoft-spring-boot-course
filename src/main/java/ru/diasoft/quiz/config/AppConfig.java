package ru.diasoft.quiz.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.io.ClassPathResource;
import ru.diasoft.quiz.dao.CsvQuestionDao;
import ru.diasoft.quiz.dao.QuestionDao;
import ru.diasoft.quiz.service.QuizService;

@Configuration
@PropertySource("classpath:application.properties")
public class AppConfig {

    @Value("${quiz.csv-path}")
    private String csvPath;

    @Value("${quiz.pass-score}")
    private int passScore;

    @Bean
    public QuestionDao csvQuestionDao() {
        return new CsvQuestionDao(new ClassPathResource(csvPath));
    }

    @Bean
    public QuizService quizService(QuestionDao questionDao) {
        return new QuizService(questionDao, passScore);
    }
}
