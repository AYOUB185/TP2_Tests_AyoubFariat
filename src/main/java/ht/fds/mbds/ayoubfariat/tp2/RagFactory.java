package ht.fds.mbds.ayoubfariat.tp2;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import dev.langchain4j.data.segment.TextSegment;

import java.nio.file.Path;

/** Ingestion simple pour les tests 5 et 6. */
public final class RagFactory {
    private RagFactory() {}

    public static ContentRetriever fromTextFile(String path) {
        Document document = FileSystemDocumentLoader.loadDocument(Path.of(path));
        return ingest(document);
    }

    public static ContentRetriever fromPdf(String path) {
        Document document = FileSystemDocumentLoader.loadDocument(Path.of(path), new ApacheTikaDocumentParser());
        return ingest(document);
    }

    private static ContentRetriever ingest(Document document) {
        EmbeddingModel embeddingModel = new BgeSmallEnV15EmbeddingModel();
        EmbeddingStore<TextSegment> store = new InMemoryEmbeddingStore<>();
        EmbeddingStoreIngestor.builder()
                .documentSplitter(DocumentSplitters.recursive(300, 30))
                .embeddingModel(embeddingModel)
                .embeddingStore(store)
                .build()
                .ingest(document);
        return EmbeddingStoreContentRetriever.builder()
                .embeddingStore(store)
                .embeddingModel(embeddingModel)
                .maxResults(3)
                .minScore(0.5)
                .build();
    }
}
