package com.nooralquran.backend.challenge;

import com.nooralquran.backend.user.AppUser;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "challenge_progress",
       uniqueConstraints = @UniqueConstraint(name = "uq_challenge_user",
               columnNames = {"user_id", "challenge_id"}))
public class ChallengeProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;

    @Column(name = "challenge_id", nullable = false, length = 100)
    private String challengeId;

    @Column(name = "current_progress", nullable = false)
    private Integer currentProgress = 0;

    @Column(name = "completed", nullable = false)
    private Boolean completed = false;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    @PreUpdate
    void updateTimestamp() { updatedAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public AppUser getUser() { return user; }
    public void setUser(AppUser user) { this.user = user; }
    public String getChallengeId() { return challengeId; }
    public void setChallengeId(String challengeId) { this.challengeId = challengeId; }
    public Integer getCurrentProgress() { return currentProgress; }
    public void setCurrentProgress(Integer value) { currentProgress = value; }
    public Boolean getCompleted() { return completed; }
    public void setCompleted(Boolean value) { completed = value; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
