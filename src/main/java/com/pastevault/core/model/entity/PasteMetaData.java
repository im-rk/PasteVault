package com.pastevault.core.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name="paste_metadata")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PasteMetaData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "short_code", nullable = false, unique = true)
    private String shortCode;

    @Column(name = "content_hash", nullable = false, unique = true)
   private String contentHash;

    private String title;

    private String language;

    @Column(name="ttl_seconds")
    private Long ttlSeconds; // Time to live in seconds

    @Column(name = "expires_at")
    private Instant expiresAt;

    @Column(name = "view_count")
    private Long viewCount;

    @Column(name = "has_password")
    private Boolean hasPassword;

    @Column(name = "password_hash")
    private String passwordHash;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) createdAt = Instant.now();
        if (viewCount == null) viewCount = 0L;
        if (hasPassword == null) hasPassword = false;
    }
}
