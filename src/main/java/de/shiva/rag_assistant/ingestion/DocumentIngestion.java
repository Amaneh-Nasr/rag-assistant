package de.shiva.rag_assistant.ingestion;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DocumentIngestion implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DocumentIngestion.class);

    private final VectorStore vectorStore;
    private final Resource[] resources;

    public DocumentIngestion(VectorStore vectorStore,
                             @Value("classpath:docs/*.md") Resource[] resources) {
        this.vectorStore = vectorStore;
        this.resources = resources;
    }

    @Override
    public void run(ApplicationArguments args) {
        TokenTextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(200)
                .withMinChunkSizeChars(100)
                .withMinChunkLengthToEmbed(10)
                .build();

        List<Document> chunks = new ArrayList<>();
        for (Resource resource : resources) {
            List<Document> documents = new TextReader(resource).get();
            chunks.addAll(splitter.apply(documents));
        }

        vectorStore.add(chunks);
        log.info("{} Textstücke aus {} Dateien gespeichert.", chunks.size(), resources.length);
    }
}