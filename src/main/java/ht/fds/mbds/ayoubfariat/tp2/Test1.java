package ht.fds.mbds.ayoubfariat.tp2;

import dev.langchain4j.model.chat.ChatModel;

/** Test 1 : premier appel à un modèle Gemini avec LangChain4j. */
public class Test1 {
    public static void main(String[] args) {
        ChatModel model = GeminiConfig.chatModel();
        String question = "Explique en trois phrases ce qu'est Jakarta EE.";
        System.out.println("Question : " + question);
        System.out.println("Réponse : " + model.chat(question));
    }
}
