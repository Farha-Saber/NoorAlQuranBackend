package com.nooralquran.backend.progress;

import com.nooralquran.backend.user.AppUser;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ReadingProgressService {
    private final ReadingProgressRepository repository;

    public ReadingProgressService(ReadingProgressRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ReadingProgress> list(AppUser user) {
        return repository.findAllByUserIdOrderByUpdatedAtDesc(user.getId());
    }

    @Transactional
    public ReadingProgress save(AppUser user, int surah, int ayah) {
        if (surah < 1 || surah > 114 || ayah < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid surah or ayah number");
        }
        ReadingProgress item = repository.findByUserIdAndSurahNumber(user.getId(), surah)
                .orElseGet(ReadingProgress::new);
        item.setUser(user);
        item.setSurahNumber(surah);
        item.setAyahNumber(ayah);
        return repository.save(item);
    }
}
