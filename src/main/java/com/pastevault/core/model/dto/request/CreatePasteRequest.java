package com.pastevault.core.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreatePasteRequest {
    @NotBlank(message = "Paste content cannot be empty")
    private String content;

    private String title;
    private String language="text";
    private Long ttlSeconds; // Time to live in seconds
    private String password;
}
