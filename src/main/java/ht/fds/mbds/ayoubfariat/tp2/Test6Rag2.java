package ht.fds.mbds.ayoubfariat.tp2;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.rag.content.retriever.ContentRetriever;

/** Test 6 : RAG sur un PDF découpé en segments. */
public class Test6Rag2 {
    public static void main(String[] args) {
        ChatModel model = GeminiConfig.loggingChatModel();
        ContentRetriever retriever = RagFactory.fromPdf("src/main/resources/support-machine-learning.pdf");
        Assistant assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(10))
                .contentRetriever(retriever)
                .build();
        ConsoleChat.run(assistant);
    }
}
