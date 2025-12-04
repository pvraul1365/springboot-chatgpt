package com.springboot.chatgpt.controller;

import com.springboot.chatgpt.dto.chatgpt.PromptRequest;
import com.springboot.chatgpt.service.ChatOllamaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * ChatGPTController.
 * ChatGPTService adapted for Ollama local API.
 * <p>
 * Created by IntelliJ, Spring Framework Guru.
 *
 * @author architecture - pvraul
 * @version 30/11/2025 - 11:08
 * @since 1.17
 */
@RestController
@RequestMapping("/api/v1/chatollama")
@RequiredArgsConstructor
@Slf4j
public class ChatOllamaController {

    private final ChatOllamaService service;

    @PostMapping
    public String chat(@RequestBody PromptRequest promptRequest) {
        log.info("Received prompt: {}", promptRequest.prompt());
        return service.getChatResponse(promptRequest);
    }

}
