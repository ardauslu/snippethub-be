package com.snippethub.snippet;

import com.snippethub.shared.ResourceNotFoundException;
import com.snippethub.snippet.events.SnippetCreatedEvent;
import com.snippethub.snippet.events.SnippetDeletedEvent;
import com.snippethub.snippet.events.SnippetUpdatedEvent;
import com.snippethub.tag.Tag;
import com.snippethub.tag.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SnippetService {

    private final SnippetRepository snippetRepository;
    private final TagService tagService;
    private final ApplicationEventPublisher events;

    @Transactional
    public Snippet create(Long authorId, String title, String description, String code,
                           String language, Set<String> tagNames) {
        Snippet snippet = new Snippet(title, description, code, language, authorId);
        snippet.setTags(tagService.resolveOrCreate(tagNames));
        snippetRepository.save(snippet);

        events.publishEvent(new SnippetCreatedEvent(
                snippet.getId(), title, description, code, language, authorId, tagNames));
        return snippet;
    }

    @Transactional
    public Snippet update(Long snippetId, Long requesterId, String title, String description,
                           String code, String language, Set<String> tagNames) {
        Snippet snippet = getOrThrow(snippetId);
        if (!snippet.getAuthorId().equals(requesterId)) {
            throw new org.springframework.security.access.AccessDeniedException(
                    "Bu snippet'i duzenleme yetkiniz yok");
        }
        snippet.applyEdit(title, description, code, language);
        snippet.setTags(tagService.resolveOrCreate(tagNames));

        events.publishEvent(new SnippetUpdatedEvent(
                snippetId, title, description, code, language, tagNames));
        return snippet;
    }

    @Transactional
    public void delete(Long snippetId, Long requesterId) {
        Snippet snippet = getOrThrow(snippetId);
        if (!snippet.getAuthorId().equals(requesterId)) {
            throw new org.springframework.security.access.AccessDeniedException(
                    "Bu snippet'i silme yetkiniz yok");
        }
        snippetRepository.delete(snippet);
        events.publishEvent(new SnippetDeletedEvent(snippetId));
    }

    @Transactional(readOnly = true)
    public Snippet getOrThrow(Long id) {
        return snippetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Snippet bulunamadi: " + id));
    }

    @Transactional(readOnly = true)
    public Page<Snippet> list(Pageable pageable) {
        return snippetRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Page<Snippet> listByLanguage(String language, Pageable pageable) {
        return snippetRepository.findByLanguageIgnoreCase(language, pageable);
    }

    @Transactional(readOnly = true)
    public Page<Snippet> listByAuthor(Long authorId, Pageable pageable) {
        return snippetRepository.findByAuthorId(authorId, pageable);
    }

    static Set<String> tagNames(Snippet snippet) {
        return snippet.getTags().stream().map(Tag::getName).collect(Collectors.toSet());
    }
}
