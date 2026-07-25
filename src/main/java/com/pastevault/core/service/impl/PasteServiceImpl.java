package com.pastevault.core.service.impl;

import com.pastevault.core.exception.PasteNotFoundException;
import com.pastevault.core.model.dto.request.CreatePasteRequest;
import com.pastevault.core.model.dto.response.PasteResponse;
import com.pastevault.core.model.entity.PasteMetaData;
import com.pastevault.core.repository.PasteMetadataRepository;
import com.pastevault.core.service.StorageService;
import com.pastevault.core.util.Base62Encoder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PasteServiceImpl implements com.pastevault.core.service.PasteService {

    private final StorageService storageService;
    private final PasteMetadataRepository pasteMetadataRepository;
    private final Base62Encoder base62Encoder;

    @Override
    public PasteResponse createPaste(CreatePasteRequest request) {
        String storageKey= UUID.randomUUID().toString();

        byte[] contentBytes=request.getContent().getBytes(StandardCharsets.UTF_8);
        storageService.store(storageKey, contentBytes);

        Instant expriresAT=null;
        if(request.getTtlSeconds()!=null && request.getTtlSeconds()>0)
        {
            expriresAT=Instant.now().plusSeconds(request.getTtlSeconds());
        }

        PasteMetaData metaData=PasteMetaData.builder()
                .title(request.getTitle())
                .language(request.getLanguage()!=null ? request.getLanguage() : "text")
                .contentHash(storageKey)
                .ttlSeconds(request.getTtlSeconds())
                .expiresAt(expriresAT)
                .viewCount(0L)
                .hasPassword(request.getPassword()!=null && !request.getPassword().isEmpty())
                .build();
        PasteMetaData savedMetaData=pasteMetadataRepository.save(metaData);
        String shortCode= base62Encoder.encode(savedMetaData.getId());
        savedMetaData.setShortCode(shortCode);
        pasteMetadataRepository.save(savedMetaData);

        return mapToResponse(savedMetaData, request.getContent());
    }


    @Transactional(readOnly = true)
    public PasteResponse getPasteByShortCode(String shortCode) {
        long id = base62Encoder.decode(shortCode);

        PasteMetaData metaData = pasteMetadataRepository.findById(id)
                .orElseThrow(() -> new PasteNotFoundException("Paste not found for short code: " + shortCode));

        byte[] contentBytes = storageService.retrieve(metaData.getContentHash());
        String content = new String(contentBytes, StandardCharsets.UTF_8);

        return mapToResponse(metaData, content);
    }

    private PasteResponse mapToResponse(PasteMetaData metadata, String content) {
        return PasteResponse.builder()
                .shortCode(metadata.getShortCode()) // Null in Phase 1, populated in Phase 2
                .title(metadata.getTitle())
                .content(content)
                .language(metadata.getLanguage())
                .viewCount(metadata.getViewCount())
                .createdAt(metadata.getCreatedAt())
                .expiresAt(metadata.getExpiresAt())
                .build();
    }
}
