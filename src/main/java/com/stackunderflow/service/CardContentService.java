package com.stackunderflow.service;

import com.stackunderflow.model.Card;
import com.stackunderflow.model.CardContent;
import com.stackunderflow.model.CardRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CardContentService {

    private final CardRepository repo;

    public CardContentService(CardRepository repo) {
        this.repo = repo;
    }

    public List<CardContent> getAll() {
        return repo.findAll().stream().map(Card::toContent).toList();
    }

    public List<CardContent> getByCategory(String category) {
        if (category == null || category.isBlank() || "all".equalsIgnoreCase(category)) {
            return getAll();
        }
        return repo.findByCategory(category).stream().map(Card::toContent).toList();
    }

    public List<String> getCategories() {
        return repo.findAll().stream()
                .map(Card::getCategory)
                .distinct()
                .sorted()
                .toList();
    }

    public CardContent saveGenerated(Card card) {
        return repo.save(card).toContent();
    }
}
