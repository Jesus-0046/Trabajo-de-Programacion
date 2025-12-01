package primeraParte;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
    	
        // Cargar palabras desde el archivo
        ArrayList<String> words = WordleFileManager.readWordsFromFile("words.txt");

        if (words.isEmpty()) {
            System.out.println("No se pudieron cargar las palabras. Verifica el archivo.");
            return;
        }

        // Iniciar el juego
        WordleGame game = new WordleGame(words);
        game.start();
    }
}
