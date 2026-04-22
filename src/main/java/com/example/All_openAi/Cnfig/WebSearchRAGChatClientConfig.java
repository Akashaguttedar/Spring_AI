package com.example.All_openAi.Cnfig;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import com.example.All_openAi.RAG.WebSearchDocumentRetriever;
import com.example.All_openAi.advisor.TokenUsageauditAdvisor;

@Configuration
public class WebSearchRAGChatClientConfig {

	
	
	
	

	@Bean(name = "chatMemoryClientwebsearch")
	public ChatClient chatMemoryClient(OpenAiChatModel openaichatmodels,ChatMemory chatMemory,RestClient.Builder restClientBuilder) {
		      Advisor simpleloggeradvisor = new SimpleLoggerAdvisor();
		      Advisor memoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory).build();		
		      Advisor webSearchRAGAdvisor  = RetrievalAugmentationAdvisor.builder().documentRetriever(WebSearchDocumentRetriever.builder().restClientBuilder(restClientBuilder)
		    		  .maxResults(5).build()).build();
		return ChatClient.builder(openaichatmodels)
				.defaultAdvisors(List.of(simpleloggeradvisor,memoryAdvisor,new TokenUsageauditAdvisor(),webSearchRAGAdvisor))
				.build();
		
	}
	
}
