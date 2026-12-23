package org.crudfeed.server.controller;

import org.crudfeed.protocol.dto.message.*;
import org.crudfeed.logic.service.MessageService;
import org.crudfeed.logic.service.UserService;
import org.crudfeed.server.security.TokenStore;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MessageController {

    private final MessageService messageService;
    private final UserService userService;
    private final TokenStore tokenStore;

    public MessageController(MessageService messageService, UserService userService, TokenStore tokenStore) {
        this.messageService = messageService;
        this.userService = userService;
        this.tokenStore = tokenStore;
    }

    @PostMapping("/messages")
    public String writeMessage(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @RequestBody WriteMessageRequestDto dto)
    {
        long senderId = tokenStore.requireUserId(authHeader);
        long receiverId = userService.getUserId(dto.receiverNickname());
        return messageService.sendMessage(senderId, receiverId, dto.content());
    }

    @GetMapping("/messages/{nickname}")
    public List<ViewMessagesResponseDto> viewMessages(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable String nickname)
    {
        long senderId = tokenStore.requireUserId(authHeader);
        long receiverId = userService.getUserId(nickname);
        return messageService.viewMessages(senderId, receiverId);
    }

    @PatchMapping("/messages")
    public String editMessage(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @RequestBody EditMessageRequestDto dto)
    {
        long senderId = tokenStore.requireUserId(authHeader);
        return messageService.editMessage(dto.messageId(), dto.content(), senderId);
    }

    @DeleteMapping("/messages/{id}")
    public String deleteMessage(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable long id)
    {
        long senderId = tokenStore.requireUserId(authHeader);
        return messageService.deleteMessage(id, senderId);
    }
}