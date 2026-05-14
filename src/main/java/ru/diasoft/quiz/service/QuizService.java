package ru.diasoft.quiz.service;

import ru.diasoft.quiz.dao.QuestionDao;
import ru.diasoft.quiz.model.AnswerOption;
import ru.diasoft.quiz.model.Question;

import java.io.PrintStream;
import java.util.List;

public class QuizService {

    private final QuestionDao questionDao;

    public QuizService(QuestionDao questionDao) {
        this.questionDao = questionDao;
    }

    public void printAllQuestions(PrintStream out) {
        List<Question> questions = questionDao.findAll();
        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);
            out.printf("%d. %s%n", i + 1, question.getText());
            if (question.isMultipleChoice()) {
                for (AnswerOption option : question.getOptions()) {
                    out.printf("   %s%n", option);
                }
            } else {
                out.println("   (Свободный ответ)");
            }
            out.println();
        }
    }
}
