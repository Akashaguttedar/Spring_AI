package com.example.All_openAi.advisor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisor;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisorChain;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;

import reactor.core.publisher.Flux;

public class TokenUsageauditAdvisorstream implements StreamAdvisor {

	private static final Logger logger = LoggerFactory.getLogger(TokenUsageauditAdvisorstream.class);

	
	@Override
	public String getName() {
		
		return this.getClass().getName();
	}

	@Override
	public int getOrder() {
		
		return 1;
	}

	@Override
	public Flux<ChatClientResponse> adviseStream(ChatClientRequest chatClientRequest,
			StreamAdvisorChain streamAdvisorChain) {
		 return streamAdvisorChain.nextStream(chatClientRequest)
		  .doOnNext(chatClientResponse -> {
			     ChatResponse chatResponse = chatClientResponse.chatResponse();
		        			     if(chatResponse.getMetadata()!= null) {
		        			    	Usage usage = chatResponse.getMetadata().getUsage();
		        			    	if(usage != null) {
		        			    		logger.info("Stream token usage details : {}",usage);
		        			    	}
		        			     }
		  });
			
	}
}
