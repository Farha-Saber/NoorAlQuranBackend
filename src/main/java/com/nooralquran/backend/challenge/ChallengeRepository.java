package com.nooralquran.backend.challenge;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ChallengeRepository extends JpaRepository<ChallengeProgress, Long> {
    List<ChallengeProgress> findAllByUserIdOrderByUpdatedAtDesc(Long userId);
    Optional<ChallengeProgress> findByUserIdAndChallengeId(Long userId, String challengeId);
}
