package com.nooralquran.backend.bookmark;

import com.nooralquran.backend.user.AppUser;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BookmarkService {
    private final BookmarkRepository repository;

    public BookmarkService(BookmarkRepository repository) { this.repository = repository; }

    @Transactional(readOnly = true)
    public List<Bookmark> list(AppUser user) {
        return repository.findAllByUserIdOrderByCreatedAtDesc(user.getId());
    }

    @Transactional
    public Bookmark add(AppUser user, int surah, int ayah, String note) {
        if (surah < 1 || surah > 114 || ayah < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid surah or ayah number");
        }
        Bookmark b = new Bookmark();
        b.setUser(user);
        b.setSurahNumber(surah);
        b.setAyahNumber(ayah);
        b.setNote(note);
        return repository.save(b);
    }

    @Transactional
    public void delete(AppUser user, Long id) {
        Bookmark b = repository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bookmark not found"));
        repository.delete(b);
    }
}
