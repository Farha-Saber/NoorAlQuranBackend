package com.nooralquran.backend.progress;

import com.nooralquran.backend.user.AppUser;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/progress")
public class ReadingProgressController {
    private final ReadingProgressService service;

    public ReadingProgressController(ReadingProgressService service) {
        this.service = service;
    }

    public record SaveProgressRequest(@Min(1) @Max(114) int surahNumber,
                                      @Min(1) int ayahNumber) {}
    public record ProgressResponse(Long id, int surahNumber, int ayahNumber, LocalDateTime updatedAt) {
        static ProgressResponse from(ReadingProgress p) {
            return new ProgressResponse(p.getId(), p.getSurahNumber(), p.getAyahNumber(), p.getUpdatedAt());
        }
    }

    @GetMapping
    public List<ProgressResponse> list(@AuthenticationPrincipal AppUser user) {
        return service.list(user).stream().map(ProgressResponse::from).toList();
    }

    @PutMapping
    public ProgressResponse save(@AuthenticationPrincipal AppUser user,
                                 @Valid @RequestBody SaveProgressRequest request) {
        return ProgressResponse.from(service.save(user, request.surahNumber(), request.ayahNumber()));
    }
}
