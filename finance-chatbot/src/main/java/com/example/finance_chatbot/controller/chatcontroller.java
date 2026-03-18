package com.example.finance_chatbot.controller;

import com.example.finance_chatbot.service.chatservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
@CrossOrigin("*")
public class chatcontroller
{
    @Autowired
    private final chatservice chatService;

    public chatcontroller(chatservice chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public String chat(@RequestBody String userInput) {
        return chatService.getResponse(userInput);
    }
}
