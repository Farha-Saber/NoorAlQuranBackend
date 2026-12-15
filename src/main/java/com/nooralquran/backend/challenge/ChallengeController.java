package com.nooralquran.backend.challenge;

import com.nooralquran.backend.user.AppUser;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/challenges")
public class ChallengeController {
    private final ChallengeService service;

    public ChallengeController(ChallengeService service) { this.service = service; }

    public record UpdateRequest(@NotBlank @Size(max = 100) String challengeId,
                                @Min(0) int currentProgress, boolean completed) {}
    public record ChallengeResponse(Long id, String challengeId, int currentProgress,
                                    boolean completed, LocalDateTime updatedAt) {
        static ChallengeResponse from(ChallengeProgress p) {
            return new ChallengeResponse(p.getId(), p.getChallengeId(),
                    p.getCurrentProgress(), p.getCompleted(), p.getUpdatedAt());
        }
    }

    @GetMapping
    public List<ChallengeResponse> list(@AuthenticationPrincipal AppUser user) {
        return service.list(user).stream().map(ChallengeResponse::from).toList();
    }

    @PutMapping
    public ChallengeResponse update(@AuthenticationPrincipal AppUser user,
                                    @Valid @RequestBody UpdateRequest request) {
        return ChallengeResponse.from(service.update(user, request.challengeId(),
                request.currentProgress(), request.completed()));
    }
}
