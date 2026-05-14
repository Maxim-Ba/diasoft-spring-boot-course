package ru.diasoft.quiz.dao;

import ru.diasoft.quiz.model.Question;

import java.util.List;

public interface QuestionDao {
    List<Question> findAll();
}
