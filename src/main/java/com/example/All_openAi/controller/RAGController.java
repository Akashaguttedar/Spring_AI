package com.example.All_openAi.controller;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api")
public class RAGController {

	
	
	
    private final ChatClient openaichatclient;
    private final VectorStore vectorStore;
    private final ChatClient webSearchchatClient;
    
    @Value("classpath:templates/systemPromptRandomDataTemplate.st")
    Resource promptTemplate;
    
    @Value("classpath:templates/systemhrpolicydocumenttemplate.st")
    Resource DocumentTemplate;
    
    public RAGController(@Qualifier("chatMemoryClient") ChatClient chatClient
    		,@Qualifier("chatMemoryClientwebsearch") ChatClient webchatClient,VectorStore vectorStore) {
		this.vectorStore = vectorStore;
		this.openaichatclient = chatClient;
		this.webSearchchatClient = webchatClient;
    }
	
    
    @GetMapping("/random/chat")
    public ResponseEntity<String> Randomchat(@RequestParam("message") String message,@RequestHeader("username") String username) {
    	SearchRequest searchRequest = SearchRequest.builder()
				.query(message)
				.topK(3)
				.similarityThreshold(0.5)
				.build();
       List<Document> similaritydoc = vectorStore.similaritySearch(searchRequest);
       String collect = similaritydoc.stream().map(m->m.getText()).collect(Collectors.joining(System.lineSeparator()));
       String content = openaichatclient.prompt().system(
    		   promptsystem-> promptsystem.text(promptTemplate).param("documents", collect)
    		   ).advisors(a -> a.param(CONVERSATION_ID, username)).user(message).call().content();
    	return ResponseEntity.ok(content);
    	}
    
    
    @GetMapping("/document/chat")
    public ResponseEntity<String> Documenchat(@RequestParam("message") String message,@RequestHeader("username") String username) {
    	SearchRequest searchRequest = SearchRequest.builder()
				.query(message)
				.topK(3)
				.similarityThreshold(0.5)
				.build();
       List<Document> similaritydoc = vectorStore.similaritySearch(searchRequest);
       String collect = similaritydoc.stream().map(m->m.getText()).collect(Collectors.joining(System.lineSeparator()));
       String content = openaichatclient.prompt().system(
    		   promptsystem-> promptsystem.text(DocumentTemplate).param("documents", collect)
    		   ).advisors(a -> a.param(CONVERSATION_ID, username)).user(message).call().content();
    	return ResponseEntity.ok(content);
    	}
    

    @GetMapping("/rag-advisor/chat")
    public ResponseEntity<String> RAG_With_advisor(@RequestParam("message") String message,@RequestHeader("username") String username) {
       String content = openaichatclient.prompt().advisors(a -> a.param(CONVERSATION_ID, username)).user(message).call().content();
    	return ResponseEntity.ok(content);
    	}
    
     @GetMapping("/rag-advisor/stream")
     public Flux<String> RAG_With_advisor_stream(@RequestParam("message") String message,@RequestParam("username") String username) {
       Flux<String> content = openaichatclient.prompt().advisors(a -> a.param(CONVERSATION_ID, username)).user(message).stream().content();
    	return content; 
    	}
    
     
     @GetMapping("/web-search/chat")
     public ResponseEntity<String> webSearchChat(@RequestHeader("username")
     String username, @RequestParam("message") String message) {
         String answer =webSearchchatClient.prompt()
                 .advisors(a -> a.param(CONVERSATION_ID, username))
                 .user(message)
                 .call().content();
         return ResponseEntity.ok(answer);
     }
    
    
    
}
