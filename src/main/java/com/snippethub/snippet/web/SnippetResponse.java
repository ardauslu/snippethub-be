package com.snippethub.snippet.web;

import com.snippethub.snippet.Snippet;
import com.snippethub.tag.Tag;

import java.time.Instant;
import java.util.Set;
import java.util.stream.Collectors;

public record SnippetResponse(
        Long id, String title, String description, String code, String language,
        Long authorId, Set<String> tags, Instant createdAt, Instant updatedAt
) {
    public static SnippetResponse from(Snippet snippet) {
        Set<String> tagNames = snippet.getTags().stream().map(Tag::getName).collect(Collectors.toSet());
        return new SnippetResponse(
                snippet.getId(), snippet.getTitle(), snippet.getDescription(), snippet.getCode(),
                snippet.getLanguage(), snippet.getAuthorId(), tagNames,
                snippet.getCreatedAt(), snippet.getUpdatedAt());
    }
}
