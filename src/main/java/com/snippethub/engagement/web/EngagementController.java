package com.snippethub.engagement.web;

import com.snippethub.engagement.Comment;
import com.snippethub.engagement.EngagementService;
import com.snippethub.shared.PageResponse;
import com.snippethub.user.internal.AuthPrincipal;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/snippets/{snippetId}")
@RequiredArgsConstructor
public class EngagementController {

    private final EngagementService engagementService;

    @PostMapping("/likes")
    @PreAuthorize("isAuthenticated()")
    public long like(@AuthenticationPrincipal AuthPrincipal principal, @PathVariable Long snippetId) {
        return engagementService.like(snippetId, principal.userId());
    }

    @DeleteMapping("/likes")
    @PreAuthorize("isAuthenticated()")
    public long unlike(@AuthenticationPrincipal AuthPrincipal principal, @PathVariable Long snippetId) {
        return engagementService.unlike(snippetId, principal.userId());
    }

    @GetMapping("/likes")
    public long likeCount(@PathVariable Long snippetId) {
        return engagementService.likeCount(snippetId);
    }

    @PostMapping("/favorite")
    @PreAuthorize("isAuthenticated()")
    public void favorite(@AuthenticationPrincipal AuthPrincipal principal, @PathVariable Long snippetId) {
        engagementService.addFavorite(snippetId, principal.userId());
    }

    @DeleteMapping("/favorite")
    @PreAuthorize("isAuthenticated()")
    public void unfavorite(@AuthenticationPrincipal AuthPrincipal principal, @PathVariable Long snippetId) {
        engagementService.removeFavorite(snippetId, principal.userId());
    }

    @PostMapping("/comments")
    @PreAuthorize("isAuthenticated()")
    public CommentResponse comment(@AuthenticationPrincipal AuthPrincipal principal,
                                    @PathVariable Long snippetId, @Valid @RequestBody CommentRequest request) {
        Comment comment = engagementService.addComment(snippetId, principal.userId(), request.body());
        return CommentResponse.from(comment);
    }

    @GetMapping("/comments")
    public PageResponse<CommentResponse> comments(@PathVariable Long snippetId, Pageable pageable) {
        return PageResponse.of(engagementService.listComments(snippetId, pageable).map(CommentResponse::from));
    }
}
