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
public class Promptempatecontroller {

	private final ChatClient openaichatclient;
	 
	private final ChatClient ollamchatclient;
	
    @Value("classpath:templates/email.st")
    private Resource emailTemplate;

    @Value("classpath:templates/it-desk-email.st")
    private Resource itDeskEmailTemplate;

   

    public Promptempatecontroller(@Qualifier("openaichatclient") ChatClient openaichatclient, 
			@Qualifier("ollamchatclient") ChatClient ollamchatclient) {
		    this.openaichatclient=openaichatclient;
		    this.ollamchatclient=ollamchatclient;
	}


    @GetMapping("/email")
    public String generateEmail(
            @RequestParam("senderName")    String senderName,
            @RequestParam("recipientName") String recipientName,
            @RequestParam("subject")       String subject,
            @RequestParam("purpose")       String purpose) {

        Map<String, Object> variables = Map.of(
                "senderName",    senderName,
                "recipientName", recipientName,
                "subject",       subject,
                "purpose",       purpose
        );

        return openaichatclient.prompt()
                .user(userSpec -> userSpec.text(new PromptTemplate(emailTemplate)
                        .render(variables))
                )
                .call()
                .content();
    }

    @GetMapping("/it-desk-email")
    public String generateItDeskEmail(
            @RequestParam("senderName") String senderName,
            @RequestParam("issueType") String issueType,
            @RequestParam("systemName") String systemName,
            @RequestParam("priority") String priority,
            @RequestParam("issueDescription") String issueDescription) {
   
        return ollamchatclient.prompt()
                .user(userSpec -> userSpec
                        .text(itDeskEmailTemplate)
                        .param("senderName", senderName)
                        .param("issueType", issueType)
                        .param("systemName", systemName)
                        .param("priority", priority)
                        .param("issueDescription", issueDescription)
                )
                .call()
                .content();
   
    }

    
  
}