package com.nooralquran.backend.progress;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ReadingProgressRepository extends JpaRepository<ReadingProgress, Long> {
    List<ReadingProgress> findAllByUserIdOrderByUpdatedAtDesc(Long userId);
    Optional<ReadingProgress> findByUserIdAndSurahNumber(Long userId, Integer surahNumber);
}
