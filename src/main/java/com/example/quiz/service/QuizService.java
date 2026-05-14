package com.example.quiz.service;

import com.example.quiz.dao.QuestionDao;
import com.example.quiz.model.AnswerOption;
import com.example.quiz.model.Question;

import java.io.PrintStream;
import java.util.List;

public class QuizService {

    private QuestionDao questionDao;

    public void setQuestionDao(QuestionDao questionDao) {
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
