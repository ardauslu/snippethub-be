package com.snippethub.search;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface SnippetSearchRepository extends ElasticsearchRepository<SnippetDocument, String> {
    Iterable<SnippetDocument> findByTitleContainingOrDescriptionContainingOrCodeContaining(
            String title, String description, String code);

    Iterable<SnippetDocument> findByLanguage(String language);
}
