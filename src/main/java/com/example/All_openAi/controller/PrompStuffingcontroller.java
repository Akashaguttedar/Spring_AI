package com.example.All_openAi.controller;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PrompStuffingcontroller {

    private final ChatClient openaichatclient;
	
	private final ChatClient ollamchatclient;

    @Value("classpath:templates/systemPromptTemplate.st")
    private Resource systemPromptTemplate;

    public PrompStuffingcontroller(@Qualifier("openaichatclient") ChatClient openaichatclient, 
			@Qualifier("ollamchatclient") ChatClient ollamchatclient) {
		    this.openaichatclient=openaichatclient;
		    this.ollamchatclient=ollamchatclient;
	}

   


    @GetMapping("/stuffing")
    public String generateIstufffing(@RequestParam("message") String message) {
        return openaichatclient.prompt()
        		.system(systemPromptTemplate)
                .user(message)
                .call()
                .content();
   
    }

    @GetMapping("/ollam/stuffing")
    public String generateollamIstufffing(@RequestParam("message") String message) throws Exception {
    	 String systemText = new String(systemPromptTemplate.getInputStream().readAllBytes());
         String finalPrompt = systemText + "\n\nUser Question: " + message;
    	
        return ollamchatclient.prompt()
                .user(finalPrompt)
                .call()
                .content();
   
    }

  
}