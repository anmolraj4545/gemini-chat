package com.gemini_chat.controller;

import com.gemini_chat.service.GeminiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/gemini/chat")
public class GeminiController
{
    private final GeminiService geminiService;

    public GeminiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping("/ask")
    public ResponseEntity<String> askQuestion(@RequestBody Map<String,String> payload)
    {
        String question=payload.get("question");
        String answer=geminiService.askQuestion(question);

        return ResponseEntity.ok(answer);
    }
}
