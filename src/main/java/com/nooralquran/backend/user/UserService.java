package com.nooralquran.backend.user;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {
    private final AppUserRepository users;
    private final PasswordEncoder encoder;

    public UserService(AppUserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    public AppUser updateName(AppUser current, String name) {
        String cleaned = name == null ? "" : name.trim();
        if (cleaned.length() < 2 || cleaned.length() > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name must be 2 to 100 characters");
        }
        current.setDisplayName(cleaned);
        return users.save(current);
    }

    public void changePassword(AppUser current, String oldPassword, String newPassword) {
        if (oldPassword == null || !encoder.matches(oldPassword, current.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Current password is incorrect");
        }
        if (newPassword == null || newPassword.length() < 8 || newPassword.length() > 72) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "New password must be 8 to 72 characters");
        }
        current.setPasswordHash(encoder.encode(newPassword));
        users.save(current);
    }
}
