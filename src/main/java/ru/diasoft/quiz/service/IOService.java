package ru.diasoft.quiz.service;

public interface IOService {
    String readLine();
    void print(String message);
    void println(String message);
    void printf(String format, Object... args);
}
