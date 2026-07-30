package com.snippethub.engagement;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    Optional<Favorite> findBySnippetIdAndUserId(Long snippetId, Long userId);
    Page<Favorite> findByUserId(Long userId, Pageable pageable);
    void deleteBySnippetIdAndUserId(Long snippetId, Long userId);
}
