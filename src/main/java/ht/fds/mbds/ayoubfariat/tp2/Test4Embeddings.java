package ht.fds.mbds.ayoubfariat.tp2;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel.TaskTypeEnum;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.store.embedding.CosineSimilarity;

import java.time.Duration;
import java.util.List;

/** Test 4 : six paires de phrases et comparaison du modèle BGE local avec l'embedding Gemini. */
public class Test4Embeddings {
    private static final List<String[]> PAIRS = List.of(
            new String[]{"Le chat dort sur le canapé.", "Un félin est endormi sur le sofa."},
            new String[]{"La température est très élevée aujourd'hui.", "Il fait extrêmement chaud aujourd'hui."},
            new String[]{"J'aime écouter de la musique classique.", "Je préfère le silence pendant mes études."},
            new String[]{"Le serveur est en panne et ne répond plus.", "L'application ne parvient plus à joindre le serveur."},
            new String[]{"Le Maroc se trouve en Afrique du Nord.", "Le Japon est un pays d'Asie de l'Est."},
            new String[]{"Il faut sauvegarder la base de données.", "Le technicien répare le clavier de l'ordinateur."}
    );

    public static void main(String[] args) {
        EmbeddingModel local = new BgeSmallEnV15EmbeddingModel();
        EmbeddingModel google = GoogleGenAiEmbeddingModel.builder()
                .apiKey(GeminiConfig.apiKey())
                .modelName("gemini-embedding-001")
                .taskType(TaskTypeEnum.SEMANTIC_SIMILARITY)
                // Le sujet propose de tester 100 ms ; 30 s évite les échecs dus à la latence réseau.
                .timeout(Duration.ofSeconds(30))
                .build();
        int i = 1;
        for (String[] pair : PAIRS) {
            Embedding aLocal = local.embed(pair[0]).content();
            Embedding bLocal = local.embed(pair[1]).content();
            Embedding aGoogle = google.embed(pair[0]).content();
            Embedding bGoogle = google.embed(pair[1]).content();
            System.out.printf("Paire %d%nA : %s%nB : %s%nBGE : %.4f | Gemini : %.4f%n%n",
                    i++, pair[0], pair[1], CosineSimilarity.between(aLocal, bLocal),
                    CosineSimilarity.between(aGoogle, bGoogle));
        }
    }
}
