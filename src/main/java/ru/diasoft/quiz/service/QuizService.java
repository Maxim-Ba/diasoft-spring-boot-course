package ru.diasoft.quiz.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import ru.diasoft.quiz.dao.QuestionDao;
import ru.diasoft.quiz.model.AnswerOption;
import ru.diasoft.quiz.model.Question;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

@Service
public class QuizService {

    private final QuestionDao questionDao;
    private final int passScore;
    private final MessageSource messageSource;
    private final Locale locale;

    public QuizService(QuestionDao questionDao,
                       @Value("${quiz.pass-score}") int passScore,
                       MessageSource messageSource,
                       Locale locale) {
        this.questionDao = questionDao;
        this.passScore = passScore;
        this.messageSource = messageSource;
        this.locale = locale;
    }

    public void runQuiz() {
        Scanner scanner = new Scanner(System.in);

        System.out.print(messageSource.getMessage("quiz.prompt.firstname", null, locale));
        String firstName = scanner.nextLine().trim();

        System.out.print(messageSource.getMessage("quiz.prompt.lastname", null, locale));
        String lastName = scanner.nextLine().trim();

        List<Question> questions = questionDao.findAll();
        int score = 0;

        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);
            System.out.printf("%n%d. %s%n", i + 1, question.getText());
            if (question.isMultipleChoice()) {
                for (AnswerOption option : question.getOptions()) {
                    System.out.printf("   %s%n", option);
                }
            }
            System.out.print(messageSource.getMessage("quiz.prompt.answer", null, locale));
            String answer = scanner.nextLine().trim();
            if (answer.equalsIgnoreCase(question.getCorrectAnswer())) {
                score++;
            }
        }

        String resultKey = score >= passScore ? "quiz.result.passed" : "quiz.result.failed";
        String result = messageSource.getMessage(resultKey, null, locale);
        String summary = messageSource.getMessage("quiz.result.summary",
                new Object[]{firstName, lastName, score, questions.size(), result}, locale);
        System.out.printf("%n%s%n", summary);
    }
}