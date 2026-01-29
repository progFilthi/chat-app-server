package com.product.chatapp.mappers;


import com.product.chatapp.dtos.ChatMessageDTO;
import com.product.chatapp.model.ChatMessage;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ChatMapper {

    //Converts Record DTO to database Entity
    public ChatMessage toEntity(ChatMessageDTO dto){
        return ChatMessage.builder()
                .sender(dto.sender())
                .content(dto.content())
                .type(dto.type())
                .timestamp(LocalDateTime.now())
                .build();
    }

    //Converts Database Entity to Record DTO
    public ChatMessageDTO toDTO(ChatMessage entity){
         return new ChatMessageDTO(
                 entity.getSender(),
                 entity.getContent(),
                 entity.getType(),
                 entity.getTimestamp() != null ? entity.getTimestamp().toString() : null
         );
    }



}
