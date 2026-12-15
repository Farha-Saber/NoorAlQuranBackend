package com.nooralquran.backend.bookmark;

import com.nooralquran.backend.user.AppUser;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bookmarks")
public class BookmarkController {
    private final BookmarkService service;

    public BookmarkController(BookmarkService service) { this.service = service; }

    public record AddBookmarkRequest(@Min(1) @Max(114) int surahNumber,
                                     @Min(1) int ayahNumber, String note) {}
    public record BookmarkResponse(Long id, int surahNumber, int ayahNumber,
                                   String note, LocalDateTime createdAt) {
        static BookmarkResponse from(Bookmark b) {
            return new BookmarkResponse(b.getId(), b.getSurahNumber(), b.getAyahNumber(),
                    b.getNote(), b.getCreatedAt());
        }
    }

    @GetMapping
    public List<BookmarkResponse> list(@AuthenticationPrincipal AppUser user) {
        return service.list(user).stream().map(BookmarkResponse::from).toList();
    }

    @PostMapping
    public BookmarkResponse add(@AuthenticationPrincipal AppUser user,
                                @Valid @RequestBody AddBookmarkRequest request) {
        return BookmarkResponse.from(service.add(user, request.surahNumber(),
                request.ayahNumber(), request.note()));
    }

    @DeleteMapping("/{id}")
    public void delete(@AuthenticationPrincipal AppUser user, @PathVariable Long id) {
        service.delete(user, id);
    }
}
