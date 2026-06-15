package com.ibank.ebankchatbotservice.discord;

import com.ibank.ebankchatbotservice.agentService.EbankAIAgentService;
import com.zgamelogic.discord.annotations.DiscordController;
import com.zgamelogic.discord.annotations.DiscordMapping;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import org.springframework.ai.chat.prompt.Prompt;

@DiscordController
public class DiscordBotController {
    private EbankAIAgentService ebankAIAgentService;

    public DiscordBotController(EbankAIAgentService ebankAIAgentService) {
        this.ebankAIAgentService = ebankAIAgentService;
    }
    @DiscordMapping
    private void perform(MessageReceivedEvent event){
        System.out.println(event);
        if(event.getAuthor().isBot()) return;
        String query = event.getMessage().getContentRaw();
        String response = ebankAIAgentService.chat(query);
        event.getChannel().sendMessage(response).queue();
    }
}
