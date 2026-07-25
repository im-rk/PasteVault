package com.pastevault.core.service;


import com.pastevault.core.model.dto.request.CreatePasteRequest;
import com.pastevault.core.model.dto.response.PasteResponse;

public interface PasteService {
    PasteResponse createPaste(CreatePasteRequest request);
    PasteResponse getPasteByShortCode(String shortCode);
}
