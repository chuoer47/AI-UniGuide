package com.example.consultant.controller;

import com.example.consultant.aiservice.ConsultantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequiredArgsConstructor
public class ChatController {
    //
    // private final OpenAiChatModel openAiChatModel;
    //
    // @RequestMapping("/chat")
    // public String chat(String message) {
    //     return openAiChatModel.chat(message);
    // }

    private final ConsultantService consultantService;

    @RequestMapping(value = "/chat", produces = "text/html;charset=utf-8")
    public Flux<String> chat(String message, String memoryId) {
        return consultantService.chat(memoryId, message);
    }
}
