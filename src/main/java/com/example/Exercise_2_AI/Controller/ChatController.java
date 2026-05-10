package com.example.Exercise_2_AI.Controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class ChatController {

    private final ChatClient openAiChatClient;
    private final ChatClient ollamaChaClient;

    public ChatController(@Qualifier("openAiChatClient") ChatClient openAiChatClient, @Qualifier("ollamaChatClient") ChatClient ollamaChaClient){
        this.openAiChatClient=openAiChatClient;
        this.ollamaChaClient=ollamaChaClient;
    }

    @GetMapping("/smart/chat")
    public String chat(@RequestParam("message") String message){
        if(message.split(" ").length <=20 || message.contains("analyze") ){
        return ollamaChaClient.prompt(message).call().content();
        }
        return openAiChatClient.prompt(message).call().content();
        }
    }

}
