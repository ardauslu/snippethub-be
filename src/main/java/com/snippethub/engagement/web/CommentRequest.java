package com.snippethub.engagement.web;

import jakarta.validation.constraints.NotBlank;

public record CommentRequest(@NotBlank String body) {
}
