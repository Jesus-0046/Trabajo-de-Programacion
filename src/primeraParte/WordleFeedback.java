package primeraParte;

public class WordleFeedback {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_WHITE = "\u001B[37m";

    // Aplica color a una letra
    private static String applyColor(String letter, String color) {
        return color + letter + ANSI_RESET;
    }

    public static String feedBackString(String guess, String secretWord) {
        StringBuilder feedback = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            char guessChar = guess.charAt(i);
            if (guessChar == secretWord.charAt(i)) {
                feedback.append(applyColor(String.valueOf(guessChar), ANSI_GREEN)); // Verde
            } else if (secretWord.contains(String.valueOf(guessChar))) {
                feedback.append(applyColor(String.valueOf(guessChar), ANSI_YELLOW)); // Amarillo
            } else {
                feedback.append(applyColor(String.valueOf(guessChar), ANSI_WHITE)); // Blanco/Gris
            }
        }
        return feedback.toString();
    }
}
