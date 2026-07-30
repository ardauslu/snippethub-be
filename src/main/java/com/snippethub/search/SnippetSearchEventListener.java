package com.snippethub.search;

import com.snippethub.snippet.events.SnippetCreatedEvent;
import com.snippethub.snippet.events.SnippetDeletedEvent;
import com.snippethub.snippet.events.SnippetUpdatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

/**
 * Snippet modulunde yayinlanan event'leri dinleyip Elasticsearch indeksini
 * senkron tutar. Spring Modulith event publication registry sayesinde
 * ES gecici olarak ayakta olmasa bile event'ler kaybolmaz, tekrar denenir.
 */
@Component
@RequiredArgsConstructor
public class SnippetSearchEventListener {

    private final SnippetSearchService searchService;

    @ApplicationModuleListener
    void on(SnippetCreatedEvent event) {
        searchService.index(event.snippetId(), event.title(), event.description(),
                event.code(), event.language(), event.authorId(), event.tags());
    }

    @ApplicationModuleListener
    void on(SnippetUpdatedEvent event) {
        searchService.index(event.snippetId(), event.title(), event.description(),
                event.code(), event.language(), null, event.tags());
    }

    @ApplicationModuleListener
    void on(SnippetDeletedEvent event) {
        searchService.remove(event.snippetId());
    }
}
