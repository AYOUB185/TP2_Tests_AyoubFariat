package ht.fds.mbds.ayoubfariat.tp2;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.output.TokenUsage;

/** Test 2 : réponse, consommation de tokens et estimation du coût pour Gemini 3.5 Flash-Lite. */
public class Test2Couts {
    private static final double INPUT_USD_PER_MILLION = 0.30;
    private static final double OUTPUT_USD_PER_MILLION = 2.50;

    public static void main(String[] args) {
        ChatModel model = GeminiConfig.chatModel();
        String question = "Explique en trois phrases ce qu'est Jakarta EE.";
        ChatResponse response = model.chat(UserMessage.from(question));
        System.out.println("Question : " + question);
        System.out.println("Réponse : " + response.aiMessage().text());
        TokenUsage usage = response.tokenUsage();
        if (usage == null || usage.inputTokenCount() == null || usage.outputTokenCount() == null) {
            System.out.println("Le fournisseur n'a pas retourné le détail des tokens.");
            return;
        }
        int input = usage.inputTokenCount();
        int output = usage.outputTokenCount();
        double cost = (input * INPUT_USD_PER_MILLION + output * OUTPUT_USD_PER_MILLION) / 1_000_000.0;
        System.out.printf("Tokens entrée : %d%nTokens sortie : %d%nTotal : %d%n", input, output, input + output);
        System.out.printf("Coût théorique au tarif standard Gemini 3.5 Flash-Lite : $%.9f%n", cost);
        System.out.printf("Requêtes comparables pour atteindre 1 USD : %.0f%n", cost > 0 ? 1.0 / cost : Double.POSITIVE_INFINITY);
        System.out.println("Hypothèse de calcul : cette requête est tarifée comme Gemini 3.5 Flash-Lite, indépendamment du modèle choisi par GEMINI_MODEL.");
        System.out.println("Tarifs utilisés : 0,30 USD / million de tokens en entrée et 2,50 USD / million en sortie.");
    }
}
