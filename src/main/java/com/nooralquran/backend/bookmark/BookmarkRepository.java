package com.nooralquran.backend.bookmark;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {
    List<Bookmark> findAllByUserIdOrderByCreatedAtDesc(Long userId);
    Optional<Bookmark> findByIdAndUserId(Long id, Long userId);
}
