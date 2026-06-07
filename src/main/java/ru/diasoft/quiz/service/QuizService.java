package ru.diasoft.quiz.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import ru.diasoft.quiz.dao.QuestionDao;
import ru.diasoft.quiz.model.AnswerOption;
import ru.diasoft.quiz.model.Question;

import java.util.List;
import java.util.Scanner;

@Service
public class QuizService {

    private final QuestionDao questionDao;
    private final int passScore;

    public QuizService(QuestionDao questionDao, @Value("${quiz.pass-score}") int passScore) {
        this.questionDao = questionDao;
        this.passScore = passScore;
    }

    public void runQuiz() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your first name: ");
        String firstName = scanner.nextLine().trim();

        System.out.print("Enter your last name: ");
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
            System.out.print("Your answer: ");
            String answer = scanner.nextLine().trim();
            if (answer.equalsIgnoreCase(question.getCorrectAnswer())) {
                score++;
            }
        }

        String result = score >= passScore ? "PASSED" : "FAILED";
        System.out.printf("%nStudent: %s %s | Score: %d/%d | Result: %s%n",
                firstName, lastName, score, questions.size(), result);
    }
}