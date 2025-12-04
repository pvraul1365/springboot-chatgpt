package com.springboot.chatgpt.dto.ollama;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * OllamaResponse.
 * DTO representing the JSON response returned by Ollama API
 * when stream=false.
 * <p>
 * Created by IntelliJ, Spring Framework Guru.
 *
 * @author architecture - pvraul
 * @version 03/12/2025 - 17:52
 * @since 1.17
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OllamaResponse {

    private String model;     // model name
    private String response;  // final generated text
    private boolean done;     // true when generation completed

}
