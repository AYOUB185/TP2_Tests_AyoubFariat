package ht.fds.mbds.ayoubfariat.tp2;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.rag.content.retriever.ContentRetriever;

/** Test 5 : RAG sur infos.txt avec priorité aux informations injectées dans les documents. */
public class Test5Rag1 {
    public static void main(String[] args) {
        ChatModel model = GeminiConfig.loggingChatModel();
        ContentRetriever retriever = RagFactory.fromTextFile("src/main/resources/infos.txt");
        Assistant assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(10))
                .contentRetriever(retriever)
                .build();
        System.out.println("Testez notamment : Comment s'appelle le chat de Pierre ?");
        System.out.println("Puis : Pierre appelle son chat. Qu'est-ce qu'il pourrait dire ?");
        System.out.println("Enfin, remplacez la capitale par Marseille dans infos.txt et reposez la question.");
        ConsoleChat.run(assistant);
    }
}
