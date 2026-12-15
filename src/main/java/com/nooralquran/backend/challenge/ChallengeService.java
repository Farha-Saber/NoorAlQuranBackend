package com.nooralquran.backend.challenge;

import com.nooralquran.backend.user.AppUser;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ChallengeService {
    private final ChallengeRepository repository;

    public ChallengeService(ChallengeRepository repository) { this.repository = repository; }

    @Transactional(readOnly = true)
    public List<ChallengeProgress> list(AppUser user) {
        return repository.findAllByUserIdOrderByUpdatedAtDesc(user.getId());
    }

    @Transactional
    public ChallengeProgress update(AppUser user, String challengeId, int progress, boolean completed) {
        if (challengeId == null || challengeId.isBlank() || challengeId.trim().length() > 100 || progress < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid challenge data");
        }
        ChallengeProgress item = repository.findByUserIdAndChallengeId(user.getId(), challengeId.trim())
                .orElseGet(ChallengeProgress::new);
        item.setUser(user);
        item.setChallengeId(challengeId.trim());
        item.setCurrentProgress(progress);
        item.setCompleted(completed);
        return repository.save(item);
    }
}
