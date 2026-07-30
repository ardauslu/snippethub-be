package com.snippethub.snippet.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record SnippetRequest(
        @NotBlank @Size(max = 150) String title,
        @Size(max = 500) String description,
        @NotBlank String code,
        @NotBlank @Size(max = 40) String language,
        Set<String> tags
) {
}
