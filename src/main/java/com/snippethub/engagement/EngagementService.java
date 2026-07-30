package com.snippethub.engagement;

import com.snippethub.shared.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EngagementService {

    private final LikeRepository likeRepository;
    private final FavoriteRepository favoriteRepository;
    private final CommentRepository commentRepository;

    @Transactional
    public long like(Long snippetId, Long userId) {
        likeRepository.findBySnippetIdAndUserId(snippetId, userId)
                .orElseGet(() -> likeRepository.save(new Like(snippetId, userId)));
        return likeRepository.countBySnippetId(snippetId);
    }

    @Transactional
    public long unlike(Long snippetId, Long userId) {
        likeRepository.deleteBySnippetIdAndUserId(snippetId, userId);
        return likeRepository.countBySnippetId(snippetId);
    }

    @Transactional(readOnly = true)
    public long likeCount(Long snippetId) {
        return likeRepository.countBySnippetId(snippetId);
    }

    @Transactional
    public void addFavorite(Long snippetId, Long userId) {
        favoriteRepository.findBySnippetIdAndUserId(snippetId, userId)
                .orElseGet(() -> favoriteRepository.save(new Favorite(snippetId, userId)));
    }

    @Transactional
    public void removeFavorite(Long snippetId, Long userId) {
        favoriteRepository.deleteBySnippetIdAndUserId(snippetId, userId);
    }

    @Transactional(readOnly = true)
    public Page<Favorite> listFavorites(Long userId, Pageable pageable) {
        return favoriteRepository.findByUserId(userId, pageable);
    }

    @Transactional
    public Comment addComment(Long snippetId, Long userId, String body) {
        if (body == null || body.isBlank()) {
            throw new BadRequestException("Yorum bos olamaz");
        }
        return commentRepository.save(new Comment(snippetId, userId, body));
    }

    @Transactional(readOnly = true)
    public Page<Comment> listComments(Long snippetId, Pageable pageable) {
        return commentRepository.findBySnippetIdOrderByCreatedAtDesc(snippetId, pageable);
    }
}
