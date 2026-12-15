package com.nooralquran.backend.progress;

import com.nooralquran.backend.user.AppUser;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reading_progress",
       uniqueConstraints = @UniqueConstraint(name = "uq_reading_user_surah",
               columnNames = {"user_id", "surah_number"}))
public class ReadingProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;

    @Column(name = "surah_number", nullable = false)
    private Integer surahNumber;

    @Column(name = "ayah_number", nullable = false)
    private Integer ayahNumber;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    @PreUpdate
    void updateTimestamp() { updatedAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public AppUser getUser() { return user; }
    public void setUser(AppUser user) { this.user = user; }
    public Integer getSurahNumber() { return surahNumber; }
    public void setSurahNumber(Integer value) { surahNumber = value; }
    public Integer getAyahNumber() { return ayahNumber; }
    public void setAyahNumber(Integer value) { ayahNumber = value; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
