package com.nooralquran.backend.tasbeeh;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TasbeehRepository extends JpaRepository<TasbeehRecord, Long> {
    List<TasbeehRecord> findAllByUserIdOrderByCreatedAtDesc(Long userId);
    Optional<TasbeehRecord> findByIdAndUserId(Long id, Long userId);
}
