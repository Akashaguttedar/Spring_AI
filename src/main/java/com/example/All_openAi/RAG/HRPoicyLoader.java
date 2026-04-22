package com.example.All_openAi.RAG;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class HRPoicyLoader {

	
	private final VectorStore vectorStore;
	
	public HRPoicyLoader(VectorStore vectorStore) {
		this.vectorStore = vectorStore;
	}
	
	@Value("classpath:Eazybytes_HR_Policies.pdf")
	Resource hrpolicy;
	
	
	@PostConstruct
	public void loadRandomData() {
	    // Simulate loading random data into the vector store
		  TikaDocumentReader tikaDocumentReader = new TikaDocumentReader(hrpolicy);
		  List<Document> sentences = tikaDocumentReader.get();
		  
		  TextSplitter textSplitter = TokenTextSplitter.builder().withChunkSize(100).withMaxNumChunks(400).build();
		  List<Document> split = textSplitter.split(sentences);
		  vectorStore.add(split);
	}
}
