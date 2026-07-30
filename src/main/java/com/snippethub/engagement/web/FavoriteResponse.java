package com.snippethub.engagement.web;

import com.snippethub.engagement.Favorite;

public record FavoriteResponse(Long snippetId, java.time.Instant createdAt) {
    public static FavoriteResponse from(Favorite favorite) {
        return new FavoriteResponse(favorite.getSnippetId(), favorite.getCreatedAt());
    }
}
