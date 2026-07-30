package com.snippethub.search;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class SnippetSearchService {

    private final SnippetSearchRepository searchRepository;

    public void index(Long snippetId, String title, String description, String code,
                       String language, Long authorId, Set<String> tags) {
        searchRepository.save(new SnippetDocument(
                String.valueOf(snippetId), title, description, code, language, authorId, tags));
    }

    public void remove(Long snippetId) {
        searchRepository.deleteById(String.valueOf(snippetId));
    }

    public List<SnippetDocument> search(String query) {
        if (query == null || query.isBlank()) {
            return List.of();
        }
        Iterable<SnippetDocument> results = searchRepository
                .findByTitleContainingOrDescriptionContainingOrCodeContaining(query, query, query);
        return toList(results);
    }

    public List<SnippetDocument> searchByLanguage(String language) {
        return toList(searchRepository.findByLanguage(language));
    }

    private List<SnippetDocument> toList(Iterable<SnippetDocument> iterable) {
        return java.util.stream.StreamSupport.stream(iterable.spliterator(), false).toList();
    }
}
