package com.example.quiz.dao;

import com.example.quiz.model.AnswerOption;
import com.example.quiz.model.Question;
import org.springframework.core.io.Resource;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CsvQuestionDao implements QuestionDao {

    private Resource csvResource;

    public void setCsvResource(Resource csvResource) {
        this.csvResource = csvResource;
    }

    @Override
    public List<Question> findAll() {
        List<Question> questions = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(csvResource.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                questions.add(parseLine(line));
            }
        } catch (IOException e) {
            throw new RuntimeException("Не удалось прочитать вопросы из ресурса: " + csvResource, e);
        }
        return questions;
    }

    private Question parseLine(String line) {
        String[] parts = line.split(";");
        String questionText = parts[0];
        List<AnswerOption> options = new ArrayList<>();
        for (int i = 1; i < parts.length; i++) {
            String[] pair = parts[i].split(":", 2);
            if (pair.length == 2) {
                options.add(new AnswerOption(pair[0].trim(), pair[1].trim()));
            }
        }
        return new Question(questionText, options.isEmpty() ? null : options);
    }
}
