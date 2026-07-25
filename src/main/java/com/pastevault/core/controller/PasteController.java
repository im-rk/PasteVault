package com.pastevault.core.controller;

import com.pastevault.core.model.dto.response.PasteResponse;
import com.pastevault.core.service.PasteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/pastes")
@RequiredArgsConstructor
public class PasteController {
    private final PasteService pasteService;

    @GetMapping("/{shortCode}")
    public ResponseEntity<PasteResponse> getPasteByShortCode(@PathVariable String shortCode) {
        PasteResponse response = pasteService.getPasteByShortCode(shortCode);
        return ResponseEntity.ok(response);
    }

}
