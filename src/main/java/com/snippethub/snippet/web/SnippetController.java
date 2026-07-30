package com.snippethub.snippet.web;

import com.snippethub.shared.PageResponse;
import com.snippethub.snippet.Snippet;
import com.snippethub.snippet.SnippetService;
import com.snippethub.user.internal.AuthPrincipal;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/snippets")
@RequiredArgsConstructor
public class SnippetController {

    private final SnippetService snippetService;

    @GetMapping
    public PageResponse<SnippetResponse> list(
            @RequestParam(required = false) String language, Pageable pageable) {
        var page = (language == null || language.isBlank())
                ? snippetService.list(pageable)
                : snippetService.listByLanguage(language, pageable);
        return PageResponse.of(page.map(SnippetResponse::from));
    }

    @GetMapping("/{id}")
    public SnippetResponse get(@PathVariable Long id) {
        return SnippetResponse.from(snippetService.getOrThrow(id));
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public SnippetResponse create(@AuthenticationPrincipal AuthPrincipal principal,
                                   @Valid @RequestBody SnippetRequest request) {
        Snippet snippet = snippetService.create(
                principal.userId(), request.title(), request.description(),
                request.code(), request.language(), safeTags(request.tags()));
        return SnippetResponse.from(snippet);
    }

    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public SnippetResponse update(@AuthenticationPrincipal AuthPrincipal principal,
                                   @PathVariable Long id, @Valid @RequestBody SnippetRequest request) {
        Snippet snippet = snippetService.update(
                id, principal.userId(), request.title(), request.description(),
                request.code(), request.language(), safeTags(request.tags()));
        return SnippetResponse.from(snippet);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public void delete(@AuthenticationPrincipal AuthPrincipal principal, @PathVariable Long id) {
        snippetService.delete(id, principal.userId());
    }

    private Set<String> safeTags(Set<String> tags) {
        return tags == null ? Set.of() : tags;
    }
}
