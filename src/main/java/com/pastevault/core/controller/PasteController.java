package com.pastevault.core.controller;

import com.pastevault.core.service.PasteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/pastes")
@RequiredArgsConstructor
public class PasteController {
    private final PasteService pasteService;

}
