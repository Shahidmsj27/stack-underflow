package com.stackunderflow.service;

import com.rometools.rome.feed.synd.SyndFeed;
import com.rometools.rome.io.SyndFeedInput;
import com.rometools.rome.io.XmlReader;
import com.stackunderflow.model.NewsItem;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class NewsService {

    private static final List<String> FEEDS = List.of(
            "https://hnrss.org/frontpage?count=15",
            "https://feeds.feedburner.com/TheHackersNews",
            "https://rss.nytimes.com/services/xml/rss/nyt/Technology.xml"
    );

    private static final long CACHE_TTL_MS = 5 * 60 * 1000;

    private List<NewsItem> cached = List.of();
    private long lastFetch = 0;

    public List<NewsItem> getNews() {
        if (System.currentTimeMillis() - lastFetch < CACHE_TTL_MS && !cached.isEmpty()) {
            return cached;
        }
        try {
            List<NewsItem> all = new ArrayList<>();
            for (String feedUrl : FEEDS) {
                try {
                    SyndFeedInput input = new SyndFeedInput();
                    SyndFeed feed = input.build(new XmlReader(URI.create(feedUrl).toURL()));
                    String source = feed.getTitle();
                    feed.getEntries().forEach(entry -> {
                        String date = "";
                        if (entry.getPublishedDate() != null) {
                            date = entry.getPublishedDate().toInstant()
                                    .atZone(ZoneId.systemDefault())
                                    .format(DateTimeFormatter.ofPattern("MMM d, yyyy"));
                        }
                        String summary = "";
                        if (entry.getDescription() != null) {
                            summary = stripHtml(entry.getDescription().getValue());
                        }
                        all.add(new NewsItem(
                                entry.getTitle(),
                                entry.getLink(),
                                summary.length() > 200 ? summary.substring(0, 200) + "..." : summary,
                                source,
                                date
                        ));
                    });
                } catch (Exception ignored) {}
            }
            all.sort((a, b) -> b.publishedDate().compareTo(a.publishedDate()));
            cached = all.stream().limit(30).collect(Collectors.toList());
            lastFetch = System.currentTimeMillis();
        } catch (Exception ignored) {}
        return cached;
    }

    private String stripHtml(String html) {
        if (html == null) return "";
        return html.replaceAll("<[^>]*>", "")
                   .replaceAll("\\s+", " ")
                   .trim();
    }
}