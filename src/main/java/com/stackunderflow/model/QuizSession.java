package com.stackunderflow.model;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
@Scope(value = "session", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class QuizSession {

    private List<Question> questions;
    private int currentIndex;
    private int score;
    private int streak;
    private int maxStreak;
    private List<Boolean> results;
    private String category;

    public QuizSession() {
        this.questions = Collections.emptyList();
        this.results = new ArrayList<>();
    }

    public void start(List<Question> questions, String category) {
        this.questions = questions != null ? questions : Collections.emptyList();
        this.category = category;
        this.currentIndex = 0;
        this.score = 0;
        this.streak = 0;
        this.maxStreak = 0;
        this.results = new ArrayList<>();
    }

    public Question getCurrentQuestion() {
        if (currentIndex >= questions.size()) {
            return null;
        }
        return questions.get(currentIndex);
    }

    public boolean answerCurrent(int selectedIndex) {
        Question q = getCurrentQuestion();
        boolean correct = q != null && selectedIndex == q.correctIndex();
        results.add(correct);
        if (correct) {
            score++;
            streak++;
            if (streak > maxStreak) maxStreak = streak;
        } else {
            streak = 0;
        }
        return correct;
    }

    public void advance() {
        currentIndex++;
    }

    public boolean isFinished() {
        return currentIndex >= questions.size() || questions.isEmpty();
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public int getTotal() {
        return questions.size();
    }

    public int getScore() {
        return score;
    }

    public int getStreak() {
        return streak;
    }

    public int getMaxStreak() {
        return maxStreak;
    }

    public boolean hasStarted() {
        return !questions.isEmpty();
    }

    public List<Boolean> getResults() {
        return List.copyOf(results);
    }

    public List<Question> getQuestions() {
        return List.copyOf(questions);
    }

    public String getCategory() {
        return category;
    }
}
