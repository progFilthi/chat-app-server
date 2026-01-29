package com.product.chatapp.service;

import com.product.chatapp.dtos.ChatMessageDTO;
import com.product.chatapp.mappers.ChatMapper;
import com.product.chatapp.model.ChatMessage;
import com.product.chatapp.repository.ChatMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatMessageService {

    private final ChatMessageRepository repository;
    private final ChatMapper mapper;

    public ChatMessageDTO saveMessage(ChatMessageDTO dto){
        ChatMessage entity = mapper.toEntity(dto);

        ChatMessage savedEntity = repository.save(entity);

        return mapper.toDTO(savedEntity);
    }
}
