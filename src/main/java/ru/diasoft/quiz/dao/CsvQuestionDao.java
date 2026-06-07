package ru.diasoft.quiz.dao;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import ru.diasoft.quiz.model.AnswerOption;
import ru.diasoft.quiz.model.Question;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Component
public class CsvQuestionDao implements QuestionDao {

    private final Resource csvResource;

    public CsvQuestionDao(@Value("${quiz.csv-path}") String csvPath) {
        this.csvResource = new ClassPathResource(csvPath);
    }

    CsvQuestionDao(Resource csvResource) {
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
            throw new RuntimeException("Could not read questions from resource: " + csvResource, e);
        }
        return questions;
    }

    private Question parseLine(String line) {
        String[] parts = line.split(";");
        String questionText = parts[0];
        String correctAnswer = parts[parts.length - 1].trim();
        List<AnswerOption> options = new ArrayList<>();
        for (int i = 1; i < parts.length - 1; i++) {
            String[] pair = parts[i].split(":", 2);
            if (pair.length == 2) {
                options.add(new AnswerOption(pair[0].trim(), pair[1].trim()));
            }
        }
        return new Question(questionText, options.isEmpty() ? null : options, correctAnswer);
    }
}