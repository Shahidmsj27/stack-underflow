package com.stackunderflow.controller;

import com.stackunderflow.model.Question;
import com.stackunderflow.model.QuizSession;
import com.stackunderflow.service.QuestionService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/quiz")
public class QuizController {

    private final QuestionService questionService;
    private final QuizSession session;

    public QuizController(QuestionService questionService, QuizSession session) {
        this.questionService = questionService;
        this.session = session;
    }

    @GetMapping("/select")
    public String selectCategory(Model model) {
        model.addAttribute("categories", questionService.getCategories());
        return "categories";
    }

    @PostMapping("/start")
    public String start(@RequestParam(defaultValue = "all") String category) {
        List<Question> questions = new java.util.ArrayList<>(questionService.getByCategory(category));
        Collections.shuffle(questions);
        session.start(questions, category);
        return "redirect:/quiz/question";
    }

    @GetMapping("/question")
    public String question(Model model) {
        if (!session.hasStarted()) {
            return "redirect:/";
        }
        if (session.isFinished()) {
            return "redirect:/quiz/results";
        }
        Question q = session.getCurrentQuestion();
        model.addAttribute("question", q);
        model.addAttribute("index", session.getCurrentIndex() + 1);
        model.addAttribute("total", session.getTotal());
        model.addAttribute("score", session.getScore());
        model.addAttribute("streak", session.getStreak());
        return "quiz";
    }

    @PostMapping("/answer")
    public String answer(@RequestParam int choice) {
        if (!session.hasStarted()) {
            return "redirect:/";
        }
        session.answerCurrent(choice);
        return "redirect:/quiz/feedback";
    }

    @GetMapping("/feedback")
    public String feedback(Model model) {
        if (!session.hasStarted()) {
            return "redirect:/";
        }
        Question q = session.getCurrentQuestion();
        List<Boolean> results = session.getResults();
        boolean correct = results.get(results.size() - 1);
        model.addAttribute("question", q);
        model.addAttribute("correct", correct);
        model.addAttribute("score", session.getScore());
        model.addAttribute("streak", session.getStreak());
        model.addAttribute("index", session.getCurrentIndex() + 1);
        model.addAttribute("total", session.getTotal());
        return "feedback";
    }

    @PostMapping("/next")
    public String next() {
        if (!session.hasStarted()) {
            return "redirect:/";
        }
        session.advance();
        if (session.isFinished()) {
            return "redirect:/quiz/results";
        }
        return "redirect:/quiz/question";
    }

    @GetMapping("/results")
    public String results(Model model,
                          @CookieValue(name = "bestScore", defaultValue = "0") int bestScore,
                          @CookieValue(name = "bestStreak", defaultValue = "0") int bestStreak,
                          HttpServletResponse response) {
        if (!session.hasStarted()) {
            return "redirect:/";
        }
        List<Boolean> results = session.getResults();
        List<Question> questions = session.getQuestions();
        int total = session.getTotal();
        int score = session.getScore();
        int maxStreak = session.getMaxStreak();
        String category = session.getCategory();

        if (score > bestScore) {
            bestScore = score;
            response.addCookie(new Cookie("bestScore", String.valueOf(bestScore)));
        }
        if (maxStreak > bestStreak) {
            bestStreak = maxStreak;
            response.addCookie(new Cookie("bestStreak", String.valueOf(bestStreak)));
        }

        model.addAttribute("results", results);
        model.addAttribute("questions", questions);
        model.addAttribute("score", score);
        model.addAttribute("total", total);
        model.addAttribute("maxStreak", maxStreak);
        model.addAttribute("bestScore", bestScore);
        model.addAttribute("bestStreak", bestStreak);
        model.addAttribute("percent", total > 0 ? (score * 100 / total) : 0);
        model.addAttribute("category", category != null ? category : "all");
        return "results";
    }
}
