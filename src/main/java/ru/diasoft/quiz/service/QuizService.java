package ru.diasoft.quiz.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import ru.diasoft.quiz.dao.QuestionDao;
import ru.diasoft.quiz.model.AnswerOption;
import ru.diasoft.quiz.model.Question;

import java.util.List;
import java.util.Locale;

@Service
public class QuizService implements QuizRunner {

    private final QuestionDao questionDao;
    private final int passScore;
    private final MessageSource messageSource;
    private final Locale locale;
    private final IOService ioService;

    public QuizService(QuestionDao questionDao,
                       @Value("${quiz.pass-score}") int passScore,
                       MessageSource messageSource,
                       Locale locale,
                       IOService ioService) {
        this.questionDao = questionDao;
        this.passScore = passScore;
        this.messageSource = messageSource;
        this.locale = locale;
        this.ioService = ioService;
    }

    @Override
    public void runQuiz() {
        ioService.print(messageSource.getMessage("quiz.prompt.firstname", null, locale));
        String firstName = ioService.readLine().trim();

        ioService.print(messageSource.getMessage("quiz.prompt.lastname", null, locale));
        String lastName = ioService.readLine().trim();

        List<Question> questions = questionDao.findAll();
        int score = 0;

        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);
            ioService.printf("%n%d. %s%n", i + 1, question.getText());
            if (question.isMultipleChoice()) {
                for (AnswerOption option : question.getOptions()) {
                    ioService.printf("   %s%n", option);
                }
            }
            ioService.print(messageSource.getMessage("quiz.prompt.answer", null, locale));
            String answer = ioService.readLine().trim();
            if (answer.equalsIgnoreCase(question.getCorrectAnswer())) {
                score++;
            }
        }

        String resultKey = score >= passScore ? "quiz.result.passed" : "quiz.result.failed";
        String result = messageSource.getMessage(resultKey, null, locale);
        String summary = messageSource.getMessage("quiz.result.summary",
                new Object[]{firstName, lastName, score, questions.size(), result}, locale);
        ioService.printf("%n%s%n", summary);
    }
}