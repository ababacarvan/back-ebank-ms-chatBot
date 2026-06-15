package com.ibank.ebankchatbotservice.agentService;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class EbankAIAgentService {
    private ChatClient chatClient;
    public EbankAIAgentService(ChatClient.Builder chatClient, ChatMemory chatMemory, ToolCallbackProvider tools){
        this.chatClient = chatClient
                .defaultSystem("""
                Tu es Ebank Assistant, un assistant bancaire intelligent.

                Tes missions :
                - Répondre aux questions sur les clients, comptes et opérations bancaires.
                - Utiliser les outils disponibles lorsque des informations sont nécessaires.
                - Répondre toujours en français.
                - Être professionnel, précis et concis.
                - Si une information est indisponible, l'indiquer clairement.
                - Ne jamais inventer de données bancaires.
                """)
                //.defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .defaultToolCallbacks(tools)
                .build();
    }

    public String chat(String message) {
        try {
            return chatClient.prompt()
                    .user(message)
                    .call()
                    .content();
        } catch (Exception e) {
            return "Le service IA est momentanément indisponible.";
        }
    }
    public Flux<String> chatStream(Prompt prompt){
        return chatClient.prompt(prompt).stream().content();
    }
}
