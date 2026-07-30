package com.snippethub.snippet.events;

import java.util.Set;

public record SnippetUpdatedEvent(
        Long snippetId, String title, String description, String code,
        String language, Set<String> tags
) {
}
