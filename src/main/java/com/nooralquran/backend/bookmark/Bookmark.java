package com.nooralquran.backend.bookmark;

import com.nooralquran.backend.user.AppUser;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookmarks")
public class Bookmark {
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

    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() { createdAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public AppUser getUser() { return user; }
    public void setUser(AppUser user) { this.user = user; }
    public Integer getSurahNumber() { return surahNumber; }
    public void setSurahNumber(Integer value) { surahNumber = value; }
    public Integer getAyahNumber() { return ayahNumber; }
    public void setAyahNumber(Integer value) { ayahNumber = value; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
