package com.snippethub.snippet.events;

import java.util.Set;

public record SnippetCreatedEvent(
        Long snippetId, String title, String description, String code,
        String language, Long authorId, Set<String> tags
) {
}
