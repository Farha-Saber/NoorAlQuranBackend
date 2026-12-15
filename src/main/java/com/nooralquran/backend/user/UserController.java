package com.nooralquran.backend.user;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    public record ProfileResponse(Long id, String username, String email, LocalDateTime createdAt) {}
    public record UpdateNameRequest(@NotBlank @Size(min = 2, max = 100) String username) {}
    public record ChangePasswordRequest(@NotBlank String oldPassword,
                                        @NotBlank @Size(min = 8, max = 72) String newPassword) {}
    public record MessageResponse(String message) {}

    @GetMapping("/me")
    public ProfileResponse me(@AuthenticationPrincipal AppUser user) {
        return new ProfileResponse(user.getId(), user.getDisplayName(), user.getEmail(), user.getCreatedAt());
    }

    @PutMapping("/me/name")
    public ProfileResponse updateName(@AuthenticationPrincipal AppUser user,
                                      @Valid @RequestBody UpdateNameRequest request) {
        AppUser updated = service.updateName(user, request.username());
        return new ProfileResponse(updated.getId(), updated.getDisplayName(),
                updated.getEmail(), updated.getCreatedAt());
    }

    @PutMapping("/me/password")
    public MessageResponse changePassword(@AuthenticationPrincipal AppUser user,
                                          @Valid @RequestBody ChangePasswordRequest request) {
        service.changePassword(user, request.oldPassword(), request.newPassword());
        return new MessageResponse("Password changed successfully");
    }
}
