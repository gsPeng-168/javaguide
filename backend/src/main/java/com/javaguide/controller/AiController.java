package com.javaguide.controller;

import com.javaguide.service.AiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/chat")
    public ResponseEntity<String> chat(@RequestBody String message) {
        return ResponseEntity.ok(aiService.chat(message));
    }

    @PostMapping("/answer")
    public ResponseEntity<String> generateAnswer(@RequestBody String question) {
        return ResponseEntity.ok(aiService.generateAnswer(question));
    }

    @PostMapping("/explain")
    public ResponseEntity<String> explainKnowledge(@RequestBody String topic) {
        return ResponseEntity.ok(aiService.explainKnowledge(topic));
    }

    @PostMapping("/mock-interview")
    public ResponseEntity<String> mockInterview(
            @RequestParam String category,
            @RequestParam String difficulty) {
        return ResponseEntity.ok(aiService.mockInterview(category, difficulty));
    }
}
