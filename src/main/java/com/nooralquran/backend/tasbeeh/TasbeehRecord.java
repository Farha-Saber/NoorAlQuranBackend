package com.nooralquran.backend.tasbeeh;

import com.nooralquran.backend.user.AppUser;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasbeeh_records")
public class TasbeehRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;

    @Column(name = "dhikr", nullable = false, length = 255)
    private String dhikr;

    @Column(name = "count", nullable = false)
    private Integer count = 0;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() { createdAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public AppUser getUser() { return user; }
    public void setUser(AppUser user) { this.user = user; }
    public String getDhikr() { return dhikr; }
    public void setDhikr(String dhikr) { this.dhikr = dhikr; }
    public Integer getCount() { return count; }
    public void setCount(Integer count) { this.count = count; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
