package com.springboot.chatgpt.service;

import com.springboot.chatgpt.dto.chatgpt.ChatGPTRequest;
import com.springboot.chatgpt.dto.chatgpt.ChatGPTResponse;
import com.springboot.chatgpt.dto.chatgpt.PromptRequest;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

/**
 * ChatGPTService
 * <p>
 * Created by IntelliJ, Spring Framework Guru.
 *
 * @author architecture - pvraul
 * @version 30/11/2025 - 10:55
 * @since 1.17
 */
@Service
@RequiredArgsConstructor
public class ChatGPTService {

    @Value("${openai.api.key}")
    private String apiKey;

    @Value("${openai.api.model}")
    private String model;

    private final RestClient restClient;

    public String getChatResponse(PromptRequest promptRequest) {
        // Implementation to interact with OpenAI API using restClient
        // and return the response based on the prompt.

        ChatGPTRequest chatGPTRequest = new ChatGPTRequest(
                model,
                List.of(new ChatGPTRequest.Message("user", promptRequest.prompt()))
        );

        try {
            ChatGPTResponse response = restClient.post()
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .body(chatGPTRequest)
                    .retrieve()
                    .body(ChatGPTResponse.class);

            return response.choices().get(0).message().content();

        } catch (HttpClientErrorException e) {
            // Catch specific HTTP errors from OpenAI API
            if (e.getStatusCode() == HttpStatus.TOO_MANY_REQUESTS) {
                return "⚠️ Has superado tu límite de solicitudes o no tienes crédito disponible en tu cuenta de OpenAI. " +
                        "Por favor, revisa tu plan o agrega crédito en https://platform.openai.com/account/billing.";
            } else if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                return "🚫 Clave API inválida o expirada. Verifica tu configuración.";
            } else {
                return "❌ Error al comunicarse con OpenAI: " + e.getStatusText();
            }
        } catch (Exception e) {
            // Catch any other unexpected errors
            return "❌ Ocurrió un error inesperado al procesar tu solicitud: " + e.getMessage();
        }
    }
}
