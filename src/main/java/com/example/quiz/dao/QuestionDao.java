package com.example.quiz.dao;

import com.example.quiz.model.Question;

import java.util.List;

public interface QuestionDao {
    List<Question> findAll();
}
