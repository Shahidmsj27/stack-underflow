package com.stackunderflow.controller;

import com.stackunderflow.model.*;
import com.stackunderflow.service.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final QuestionService questionService;
    private final CardContentService cardService;
    private final CardGeneratorService cardGenerator;
    private final NewsService newsService;
    private final BookmarkRepository bookmarkRepo;

    public ApiController(QuestionService questionService, CardContentService cardService,
                         CardGeneratorService cardGenerator, NewsService newsService,
                         BookmarkRepository bookmarkRepo) {
        this.questionService = questionService;
        this.cardService = cardService;
        this.cardGenerator = cardGenerator;
        this.newsService = newsService;
        this.bookmarkRepo = bookmarkRepo;
    }

    @GetMapping("/questions")
    public List<Question> getQuestions(@RequestParam(defaultValue = "all") String category) {
        return questionService.getByCategory(category);
    }

    @GetMapping("/cards")
    public List<CardContent> getCards(@RequestParam(defaultValue = "all") String category) {
        return cardService.getByCategory(category);
    }

    @GetMapping("/categories")
    public List<String> getCategories() {
        return cardService.getCategories();
    }

    @GetMapping("/cards/generate")
    public CardContent generateCard(@RequestParam(defaultValue = "all") String category,
                                    @RequestParam String apiKey) {
        return cardGenerator.generate(apiKey, category);
    }

    @GetMapping("/news")
    public List<NewsItem> getNews() {
        return newsService.getNews();
    }

    @PostMapping("/bookmarks/toggle")
    public Map<String, Object> toggleBookmark(@RequestParam String cardId, @RequestParam String deviceUuid) {
        var existing = bookmarkRepo.findByCardIdAndDeviceUuid(cardId, deviceUuid);
        if (existing.isPresent()) {
            bookmarkRepo.delete(existing.get());
            return Map.of("bookmarked", false, "cardId", cardId);
        }
        bookmarkRepo.save(new Bookmark(cardId, deviceUuid));
        return Map.of("bookmarked", true, "cardId", cardId);
    }

    @GetMapping("/bookmarks")
    public List<String> getBookmarkedIds(@RequestParam String deviceUuid) {
        return bookmarkRepo.findByDeviceUuid(deviceUuid)
                .stream().map(Bookmark::getCardId).toList();
    }
}
