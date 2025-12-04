package com.springboot.chatgpt.dto.ollama;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * OllamaRequest.
 * DTO representing the request body required by Ollama API.
 * <p>
 * Created by IntelliJ, Spring Framework Guru.
 *
 * @author architecture - pvraul
 * @version 03/12/2025 - 17:50
 * @since 1.17
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OllamaRequest {

    private String model;   // model name (ex: llama3:latest)
    private String prompt;  // user prompt
    private boolean stream; // disable streaming (NDJSON) for JSON response

}
