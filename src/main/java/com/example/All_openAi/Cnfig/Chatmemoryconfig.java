package com.example.All_openAi.Cnfig;

import java.util.List;

import com.example.All_openAi.advisor.TokenUsageauditAdvisor;
import com.example.All_openAi.advisor.TokenUsageauditAdvisorstream;
import com.example.All_openAi.controller.Structuraloutputcontroller;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Chatmemoryconfig {

    
	
	
	@Bean
	public ChatMemory chatmemory(JdbcChatMemoryRepository jdbcChatMemoryRepository) {
		ChatMemory chatMemory = MessageWindowChatMemory.builder().maxMessages(10).chatMemoryRepository(jdbcChatMemoryRepository).build();
		return chatMemory;
	}
	
	
	
	@Bean(name = "chatMemoryClient")
	public ChatClient chatMemoryClient(OpenAiChatModel openaichatmodels,ChatMemory chatMemory,RetrievalAugmentationAdvisor retrieavl) {
		      Advisor simpleloggeradvisor = new SimpleLoggerAdvisor();
		      Advisor memoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory).build();		
		return ChatClient.builder(openaichatmodels)
				.defaultAdvisors(List.of(simpleloggeradvisor,memoryAdvisor,retrieavl,new TokenUsageauditAdvisor()))
				.build();
		
	}
	
	/*
	 * @Bean(name = "chatMemoryClient") public ChatClient
	 * chatMemoryClient(OpenAiChatModel openaichatmodels,DataSource dataSource) {
	 * ChatMemory chatMemory=MessageWindowChatMemory.builder().maxMessages(10).
	 * chatMemoryRepository(JdbcChatMemoryRepository.builder().dataSource(dataSource
	 * ).build()).build(); Advisor simpleloggeradvisor = new SimpleLoggerAdvisor();
	 * Advisor memoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory).build();
	 * return ChatClient.builder(openaichatmodels)
	 * .defaultAdvisors(List.of(simpleloggeradvisor,memoryAdvisor)) .build();
	 * 
	 * }
	 */
	
	@Bean
	public RetrievalAugmentationAdvisor retrievalAugmentationAdvisor(@Qualifier("customVectorStore") VectorStore vectorStore) {
		return RetrievalAugmentationAdvisor.builder()
				.documentRetriever(VectorStoreDocumentRetriever.builder().vectorStore(vectorStore).topK(3)
				.similarityThreshold(0.5).build())
				.build();
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
