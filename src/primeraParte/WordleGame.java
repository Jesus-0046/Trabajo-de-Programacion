package primeraParte;

import java.util.ArrayList;
import java.util.Scanner;

public class WordleGame {
    private static final int MAX_TRIES = 6;
    private static final int WORD_LENGTH = 5;

    private ArrayList<String> fileWords;
    private String secretWord;
    private int remainingAttempts;
    private ArrayList<String> triesHistory;

    // Constructor
    public WordleGame(ArrayList<String> fileWords) {
        this.fileWords = fileWords;
        this.secretWord = selectRandomWord(fileWords);
        this.remainingAttempts = MAX_TRIES;
        this.triesHistory = new ArrayList<>();
    }

    // Selecciona una palabra aleatoria
    private String selectRandomWord(ArrayList<String> words) {
        int randomIndex = (int) (Math.random() * words.size());
        return words.get(randomIndex);
    }

    // Inicia el juego
    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("¡Bienvenido a Wordle!");
        System.out.println("Tienes " + MAX_TRIES + " intentos para adivinar la palabra.");

        while (remainingAttempts > 0) {
            System.out.print("Intento #" + (MAX_TRIES - remainingAttempts + 1) + ": ");
            String guess = getUserInput(scanner);

            triesHistory.add(guess);
            showTriesHistory();

            if (guess.equals(secretWord)) {
                System.out.println("¡Felicidades! Has adivinado la palabra: " + secretWord);
                saveGameLog();
                return;
            }

            String feedback = WordleFeedback.feedBackString(guess, secretWord);
            System.out.println(feedback);

            remainingAttempts--;
            System.out.println("Te quedan " + remainingAttempts + " intentos.");
        }

        System.out.println("¡Agotaste tus intentos! La palabra era: " + secretWord);
        saveGameLog();
    }

    // Muestra el historial de intentos
    private void showTriesHistory() {
        System.out.println("Historial de intentos:");
        for (String attempt : triesHistory) {
            System.out.println(attempt);
        }
    }

    // Obtiene la palabra ingresada por el usuario
    private String getUserInput(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.length() == WORD_LENGTH) {
                return input;
            }
            System.out.println("La palabra debe tener exactamente 5 letras. Intenta de nuevo.");
        }
    }

    // Guarda el registro de la partida
    private void saveGameLog() {
        StringBuilder log = new StringBuilder();
        log.append("Palabra secreta: ").append(secretWord).append("\n");
        log.append("Intentos:\n");
        for (String attempt : triesHistory) {
            log.append(attempt).append("\n");
        }
        WordleFileManager.saveGameToFile("game_log.txt", log.toString());
    }
}

