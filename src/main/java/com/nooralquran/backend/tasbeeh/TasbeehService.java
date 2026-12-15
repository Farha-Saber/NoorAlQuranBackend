package com.nooralquran.backend.tasbeeh;

import com.nooralquran.backend.user.AppUser;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TasbeehService {
    private final TasbeehRepository repository;

    public TasbeehService(TasbeehRepository repository) { this.repository = repository; }

    @Transactional(readOnly = true)
    public List<TasbeehRecord> list(AppUser user) {
        return repository.findAllByUserIdOrderByCreatedAtDesc(user.getId());
    }

    @Transactional
    public TasbeehRecord create(AppUser user, String dhikr, int count) {
        if (dhikr == null || dhikr.isBlank() || dhikr.trim().length() > 255 || count < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid dhikr or count");
        }
        TasbeehRecord record = new TasbeehRecord();
        record.setUser(user);
        record.setDhikr(dhikr.trim());
        record.setCount(count);
        return repository.save(record);
    }

    @Transactional
    public TasbeehRecord updateCount(AppUser user, Long id, int count) {
        if (count < 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Count cannot be negative");
        TasbeehRecord record = repository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tasbeeh record not found"));
        record.setCount(count);
        return repository.save(record);
    }

    @Transactional
    public void delete(AppUser user, Long id) {
        TasbeehRecord record = repository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tasbeeh record not found"));
        repository.delete(record);
    }
}
