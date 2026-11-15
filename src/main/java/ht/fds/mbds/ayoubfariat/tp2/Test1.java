package ht.fds.mbds.ayoubfariat.tp2;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;

/** Test 1 : appel direct à Gemini, question sur l'heure et conservation manuelle de l'historique. */
public class Test1 {
    public static void main(String[] args) {
        ChatModel model = GeminiConfig.chatModel();

        String questionSimple = "Explique en trois phrases ce qu'est Jakarta EE.";
        System.out.println("Question simple : " + questionSimple);
        System.out.println("Réponse : " + model.chat(questionSimple));

        String questionHeure = "Quelle heure est-il actuellement à Casablanca ?";
        System.out.println("\nQuestion sur l'heure : " + questionHeure);
        System.out.println("Réponse : " + model.chat(questionHeure));
        System.out.println("Remarque : un ChatModel seul ne fournit pas automatiquement une horloge en temps réel.");

        String presentation = "Bonjour, je m'appelle Ayoub Fariat.";
        ChatResponse premiereReponse = model.chat(UserMessage.from(presentation));
        System.out.println("\nQuestion 1 : " + presentation);
        System.out.println("Réponse 1 : " + premiereReponse.aiMessage().text());

        String questionNom = "Comment est-ce que je m'appelle ?";
        ChatResponse deuxiemeReponse = model.chat(
                UserMessage.from(presentation),
                premiereReponse.aiMessage(),
                UserMessage.from(questionNom));
        System.out.println("Question 2 : " + questionNom);
        System.out.println("Réponse 2 : " + deuxiemeReponse.aiMessage().text());
    }
}
