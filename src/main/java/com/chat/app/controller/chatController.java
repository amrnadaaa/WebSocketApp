package com.chat.app.controller;

import com.chat.app.model.chatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class chatController {
    // any message at this endpoint it broadcast to all subscribe at channel messages
    @MessageMapping("sendMessage")
    @SendTo("/topic/messages")
    public chatMessage sendMessage(chatMessage message){
        return message;
    }
    // thimeleaf engin
    @GetMapping("/chat")
    public String chat(){

        return "chat";
    }

}
