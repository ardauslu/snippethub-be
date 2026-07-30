package com.snippethub.snippet;

import com.snippethub.tag.Tag;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "snippet")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Snippet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String code;

    @Column(nullable = false, length = 40)
    private String language;

    @Column(name = "author_id", nullable = false)
    private Long authorId;

    @ManyToMany
    @JoinTable(
            name = "snippet_tag",
            joinColumns = @JoinColumn(name = "snippet_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    private Set<Tag> tags = new LinkedHashSet<>();

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    public Snippet(String title, String description, String code, String language, Long authorId) {
        this.title = title;
        this.description = description;
        this.code = code;
        this.language = language;
        this.authorId = authorId;
    }

    public void applyEdit(String title, String description, String code, String language) {
        this.title = title;
        this.description = description;
        this.code = code;
        this.language = language;
        this.updatedAt = Instant.now();
    }
}
