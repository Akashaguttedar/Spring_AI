package com.example.All_openAi.Cnfig;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.All_openAi.advisor.TokenUsageauditAdvisor;

@Configuration
public class ChatClientConfig {


    @Bean
	public ChatClient openaichatclient(OpenAiChatModel openaichatmodels) {
    	
    	OpenAiChatOptions options = OpenAiChatOptions.builder()
				.model("gpt-5.4-nano")
				.maxTokens(150)
				.temperature(0.8)
				.build();
		return ChatClient.builder(openaichatmodels)
				.defaultOptions(options)
				.defaultAdvisors(List.of(new SimpleLoggerAdvisor(),new TokenUsageauditAdvisor()))
				/*
				 * .defaultSystem("- Only answer sports-related queries.\n" +
				 * "- If the question is not related to sports, respond with:\n" +
				 * "  \"I can only help with sports-related questions.\"")
				 */
				.build();
	}

   	@Bean
	public ChatClient ollamchatclient(OllamaChatModel ollamcchatmodels) {
   		
   		OllamaChatOptions options = OllamaChatOptions.builder()
   				                				.model("llama3.2:1b").temperature(0.8).build();
   				
		return ChatClient.builder(ollamcchatmodels)
				.defaultOptions(options)
				.defaultAdvisors(List.of(new SimpleLoggerAdvisor(),new TokenUsageauditAdvisor()))
				.defaultSystem("- Only answer sports-related queries.\n"
						+ "- If the question is not related to sports, respond with:\n"
						+ "  \"I can only help with sports-related questions.\"")
				.build();
	}
}
