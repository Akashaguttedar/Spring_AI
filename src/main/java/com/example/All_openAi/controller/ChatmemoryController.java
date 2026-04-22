package com.example.All_openAi.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RestController
@RequestMapping("/api")
public class ChatmemoryController {

	
	

	private final ChatClient openaichatclient;

    
    public ChatmemoryController(@Qualifier("chatMemoryClient") ChatClient chatClient) {
		this.openaichatclient = chatClient;
    }
	
    
    @GetMapping("/chat-memory")
    public String getMethod(@RequestParam("message") String message) {
    	return openaichatclient.prompt().user(message).call().content();
    }
    
    
    @GetMapping("/chat-memory-id")
    public String getmethodid(@RequestParam("message") String message,@RequestHeader("username") String username) {
    	return openaichatclient.prompt().advisors(advisorsep -> {
    		advisorsep.param(CONVERSATION_ID, username);
    	}).user(message).call().content();
    	
    	}
       
      
}
