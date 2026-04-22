package com.example.All_openAi.Cnfig;


import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.qdrant.QdrantVectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.qdrant.client.QdrantClient;
import io.qdrant.client.QdrantGrpcClient;

@Configuration
public class VecorConfig {

	@Value("${spring.ai.vectorstore.qdrant.host:localhost}")
	private String qdrantHost;

	@Value("${spring.ai.vectorstore.qdrant.port:6334}")
	private int qdrantPort;

	@Value("${spring.ai.vectorstore.qdrant.collection-name:ASG}")
	private String collectionName;

	@Bean
	public QdrantClient qdrantClient() {
		return new QdrantClient(QdrantGrpcClient.newBuilder(qdrantHost, qdrantPort, false).build());
	}

	@Bean(name = "customVectorStore")
	public VectorStore vectorStoreget(QdrantClient qdrantClient,
	        @Qualifier("openAiEmbeddingModel") EmbeddingModel embeddingModel) {
	    return QdrantVectorStore.builder(qdrantClient, embeddingModel)
	    		.collectionName(collectionName)
	    		.initializeSchema(true)
	            .build();
	}
}