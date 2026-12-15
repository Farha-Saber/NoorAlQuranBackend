package com.nooralquran.backend.tasbeeh;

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
@RequestMapping("/api/tasbeeh")
public class TasbeehController {
    private final TasbeehService service;

    public TasbeehController(TasbeehService service) { this.service = service; }

    public record CreateRequest(@NotBlank @Size(max = 255) String dhikr, @Min(0) int count) {}
    public record UpdateCountRequest(@Min(0) int count) {}
    public record TasbeehResponse(Long id, String dhikr, int count, LocalDateTime createdAt) {
        static TasbeehResponse from(TasbeehRecord r) {
            return new TasbeehResponse(r.getId(), r.getDhikr(), r.getCount(), r.getCreatedAt());
        }
    }

    @GetMapping
    public List<TasbeehResponse> list(@AuthenticationPrincipal AppUser user) {
        return service.list(user).stream().map(TasbeehResponse::from).toList();
    }

    @PostMapping
    public TasbeehResponse create(@AuthenticationPrincipal AppUser user,
                                  @Valid @RequestBody CreateRequest request) {
        return TasbeehResponse.from(service.create(user, request.dhikr(), request.count()));
    }

    @PatchMapping("/{id}")
    public TasbeehResponse update(@AuthenticationPrincipal AppUser user, @PathVariable Long id,
                                  @Valid @RequestBody UpdateCountRequest request) {
        return TasbeehResponse.from(service.updateCount(user, id, request.count()));
    }

    @DeleteMapping("/{id}")
    public void delete(@AuthenticationPrincipal AppUser user, @PathVariable Long id) {
        service.delete(user, id);
    }
}
