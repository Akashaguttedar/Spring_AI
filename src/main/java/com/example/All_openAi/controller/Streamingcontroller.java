package com.example.All_openAi.controller;

import java.util.stream.Stream;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;




@RestController
@RequestMapping("/api")
public class Streamingcontroller {

	private final ChatClient openaichatclient;

   
    public Streamingcontroller(@Qualifier("openaichatclient") ChatClient chatClient) {
		this.openaichatclient = chatClient;
    }

   
    @GetMapping("/stream")
    public Flux<String> getMethod(@RequestParam("message") String message) {
        return openaichatclient.prompt().system("- Only answer IT Desk -related queries.\n"
        		+ "- If the question is not related to IT desk, respond with:\n"
        		+ "  \"I can only help with IT desk -related questions.\"").user(message).stream().content();
        
        
    }
    
    
}
