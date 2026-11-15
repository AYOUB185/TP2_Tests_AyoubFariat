package ht.fds.mbds.ayoubfariat.tp2;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;

import java.util.Map;
import java.util.Scanner;

/** Test 3 : PromptTemplate avec une variable puis avec deux variables. */
public class Test3Traducteur {
    public static void main(String[] args) {
        ChatModel model = GeminiConfig.chatModel();
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Texte à traduire : ");
            String text = scanner.nextLine();
            PromptTemplate englishTemplate = PromptTemplate.from("Traduis en anglais le texte suivant : {{text}}");
            Prompt englishPrompt = englishTemplate.apply(Map.of("text", text));
            System.out.println("Traduction anglaise : " + model.chat(englishPrompt.text()));

            System.out.print("Langue cible (ex. espagnol) : ");
            String language = scanner.nextLine();
            PromptTemplate flexibleTemplate = PromptTemplate.from("Traduis en {{targetLanguage}} le texte suivant : {{text}}");
            Prompt flexiblePrompt = flexibleTemplate.apply(Map.of("targetLanguage", language, "text", text));
            System.out.println("Traduction demandée : " + model.chat(flexiblePrompt.text()));
        }
    }
}
