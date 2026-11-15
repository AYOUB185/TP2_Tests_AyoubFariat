package ht.fds.mbds.ayoubfariat.tp2;

import dev.langchain4j.service.SystemMessage;

public interface AssistantMeteo {
    @SystemMessage("Tu es un assistant généraliste. Pour les questions météo ou parapluie, utilise d'abord geolocaliser si l'utilisateur donne une ville, puis previsionsPluie. N'invente jamais de prévisions. Si la ville est inconnue, explique-le clairement. Pour les questions sans rapport avec la météo, réponds normalement.")
    String chat(String userMessage);
}
