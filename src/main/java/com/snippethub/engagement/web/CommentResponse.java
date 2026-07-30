package com.snippethub.engagement.web;

import com.snippethub.engagement.Comment;

import java.time.Instant;

public record CommentResponse(Long id, Long snippetId, Long userId, String body, Instant createdAt) {
    public static CommentResponse from(Comment comment) {
        return new CommentResponse(comment.getId(), comment.getSnippetId(), comment.getUserId(),
                comment.getBody(), comment.getCreatedAt());
    }
}
