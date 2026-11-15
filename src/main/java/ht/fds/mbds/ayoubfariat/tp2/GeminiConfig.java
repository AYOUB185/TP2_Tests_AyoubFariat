package ht.fds.mbds.ayoubfariat.tp2;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;

/** Centralise la configuration Gemini sans jamais stocker la clé dans le code. */
public final class GeminiConfig {
    private GeminiConfig() {}

    public static String apiKey() {
        String key = System.getenv("GEMINI_API_KEY");
        if (key == null || key.isBlank()) key = System.getenv("GOOGLE_AI_GEMINI_API_KEY");
        if (key == null || key.isBlank()) {
            throw new IllegalStateException("Définissez GEMINI_API_KEY dans les variables d'environnement.");
        }
        return key;
    }

    /** Gemini 3.8 Flash est utilisé par défaut (le nom peut être changé sans modifier le code). */
    public static String modelName() {
        String name = System.getenv("GEMINI_MODEL");
        return (name == null || name.isBlank()) ? "gemini-3.8-flash" : name;
    }

    public static ChatModel chatModel() {
        return GoogleGenAiChatModel.builder()
                .apiKey(apiKey())
                .modelName(modelName())
                .temperature(0.7)
                .build();
    }

    public static ChatModel loggingChatModel() {
        return GoogleGenAiChatModel.builder()
                .apiKey(apiKey())
                .modelName(modelName())
                .temperature(0.7)
                .logRequestsAndResponses(true)
                .build();
    }
}
