package com.ibank.ebankchatbotservice.controller;

import com.ibank.ebankchatbotservice.agentService.EbankAIAgentService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class EbankChatBotController {
    private EbankAIAgentService ebankAIAgentService;
    public EbankChatBotController(EbankAIAgentService ebankAIAgentService){
        this.ebankAIAgentService = ebankAIAgentService;
    }
    @GetMapping(value = "/chat", produces = MediaType.TEXT_PLAIN_VALUE)
    public String chat(@RequestParam(name = "message", defaultValue = "Bonjour") String message) {
        try {
            return ebankAIAgentService.chat(message);
        } catch (Exception e) {
            return "Le service IA est momentanément indisponible.";
        }
    }
    @GetMapping(value = "/chat-stream", produces = MediaType.TEXT_PLAIN_VALUE)
    public Flux<String> chatStream(@RequestParam(name = "message", defaultValue = "Bonjour") String message) {
            return ebankAIAgentService.chatStream(new Prompt(message));

    }
}
