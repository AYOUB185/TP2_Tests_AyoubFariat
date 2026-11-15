package ht.fds.mbds.ayoubfariat.tp2;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.service.AiServices;

/** Test 7 : assistant outillé avec les deux outils Open-Meteo et logs des échanges JSON. */
public class Test7Outils {
    public static void main(String[] args) {
        AssistantMeteo assistant = AiServices.builder(AssistantMeteo.class)
                .chatModel(GeminiConfig.loggingChatModel())
                .chatMemory(MessageWindowChatMemory.withMaxMessages(20))
                .tools(new MeteoTool())
                .build();
        System.out.println("Essayez Paris, puis une ville inconnue comme Zzyzx.");
        ConsoleChat.run(assistant);
    }
}
