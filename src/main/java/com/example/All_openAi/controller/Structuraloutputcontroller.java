package com.example.All_openAi.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.ai.converter.MapOutputConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.All_openAi.model.CountryCities;




@RestController
@RequestMapping("/api")
public class Structuraloutputcontroller {

	private final ChatClient chatclient;

   
	  public Structuraloutputcontroller(@Qualifier("openaichatclient") ChatClient chatClient) {
			this.chatclient = chatClient;
	    }

   
    @GetMapping("/chat-bean")
    public ResponseEntity<CountryCities> getMethod(@RequestParam("message") String message) {
         CountryCities entity = chatclient.prompt().user(message).call().entity(CountryCities.class);
        return ResponseEntity.ok(entity);
    }
    
    @GetMapping("/chat-bean-list")
    public ResponseEntity<List<String>> listStructural(@RequestParam("message") String message) {
        List<String> entity = chatclient.prompt().user(message).call().entity(new ListOutputConverter());
        return ResponseEntity.ok(entity);
    }
    
    
    @GetMapping("/chat-bean-map")
    public ResponseEntity<Map<String, Object>> MapStructural(@RequestParam("message") String message) {
        Map<String, Object> entity = chatclient.prompt().user(message).call().entity(new MapOutputConverter());
        return ResponseEntity.ok(entity);
    }
    
    @GetMapping("/chat-bean-pojo")
    public ResponseEntity<List<String>> PojoStructural(@RequestParam("message") String message) {
    List<String> entity = chatclient.prompt().user(message).call().entity(new ParameterizedTypeReference<List<String>>() {});
        return ResponseEntity.ok(entity);
    }
    
    
}
