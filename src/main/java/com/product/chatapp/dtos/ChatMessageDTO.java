package com.product.chatapp.dtos;

import com.product.chatapp.model.ChatMessage;

public record ChatMessageDTO(
        String sender,
        String content,
        ChatMessage.MessageType type,
        String timestamp
) {
}
