package com.snippethub.engagement;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LikeRepository extends JpaRepository<Like, Long> {
    Optional<Like> findBySnippetIdAndUserId(Long snippetId, Long userId);
    long countBySnippetId(Long snippetId);
    void deleteBySnippetIdAndUserId(Long snippetId, Long userId);
}
