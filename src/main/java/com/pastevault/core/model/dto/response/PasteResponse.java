package com.pastevault.core.model.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class PasteResponse {
    private String shortCode;
    private String title;
    private String content;
    private String language;
    private Long viewCount;
    private Instant createdAt;
    private Instant expiresAt;
}
