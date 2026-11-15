package ht.fds.mbds.ayoubfariat.tp2;

import java.util.Scanner;

/** Boucle de conversation réutilisée dans les tests RAG. */
public final class ConsoleChat {
    private ConsoleChat() {}

    public static void run(Assistant assistant) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Conversation démarrée. Tapez /quit pour terminer.");
            while (true) {
                System.out.print("Vous : ");
                if (!scanner.hasNextLine()) break;
                String question = scanner.nextLine().trim();
                if (question.equalsIgnoreCase("/quit")) break;
                if (question.isBlank()) continue;
                System.out.println("Gemini : " + assistant.chat(question));
            }
        }
    }
}
