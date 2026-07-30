package com.snippethub.snippet;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SnippetRepository extends JpaRepository<Snippet, Long> {
    Page<Snippet> findByLanguageIgnoreCase(String language, Pageable pageable);
    Page<Snippet> findByAuthorId(Long authorId, Pageable pageable);
}
