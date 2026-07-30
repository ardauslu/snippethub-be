package com.snippethub.search.web;

import com.snippethub.search.SnippetDocument;
import com.snippethub.search.SnippetSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/search")
@RequiredArgsConstructor
public class SearchController {

    private final SnippetSearchService searchService;

    @GetMapping
    public List<SnippetDocument> search(@RequestParam String q) {
        return searchService.search(q);
    }

    @GetMapping("/by-language")
    public List<SnippetDocument> byLanguage(@RequestParam String language) {
        return searchService.searchByLanguage(language);
    }
}
