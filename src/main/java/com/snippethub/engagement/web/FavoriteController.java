package com.snippethub.engagement.web;

import com.snippethub.engagement.EngagementService;
import com.snippethub.shared.PageResponse;
import com.snippethub.user.internal.AuthPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Giris yapmis kullanicinin favori snippet listesini dondurur.
 * Sadece snippetId listesi doner; detaylar icin frontend /api/snippets/{id}
 * uzerinden ayrica cagri yapar (modul siniri: engagement, snippet entity'sine
 * dogrudan erismiyor).
 */
@RestController
@RequestMapping("/api/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final EngagementService engagementService;

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public PageResponse<FavoriteResponse> myFavorites(@AuthenticationPrincipal AuthPrincipal principal,
                                                        Pageable pageable) {
        return PageResponse.of(engagementService.listFavorites(principal.userId(), pageable).map(FavoriteResponse::from));
    }
}
