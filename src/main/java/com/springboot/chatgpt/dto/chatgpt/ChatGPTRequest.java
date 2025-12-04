package com.springboot.chatgpt.dto.chatgpt;

import java.util.List;

public record ChatGPTRequest(
        String model,
        List<Message> messages
) {

    public static record Message(
            String role,
            String content
    ) {}

}
