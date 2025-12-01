package primeraParte;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class WordleFileManager {

    // Lee las palabras desde un archivo y las devuelve en un Array
    public static ArrayList<String> readWordsFromFile(String filename) {
        ArrayList<String> words = new ArrayList<>();
        try {
            File file = new File(filename);
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String word = scanner.nextLine().trim();
                if (word.length() == 5) { // Solo palabras de 5 letras
                    words.add(word.toUpperCase());
                }
            }
            scanner.close();
        } catch (Exception e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        return words;
    }

    // Guarda partida en un archivo
    public static void saveGameToFile(String filename, String gameLog) {
        try (FileWriter writer = new FileWriter(filename, true)) {
            writer.write(gameLog + "\n");
        } catch (IOException e) {
            System.out.println("Error al guardar la partida: " + e.getMessage());
        }
    }
}