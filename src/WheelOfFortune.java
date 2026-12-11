import java.util.Random;
import java.util.Scanner;

public class WheelOfFortune {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] words = {"JAVA", "PROGRAMMING", "ARRAY", "BISHKEK", "ALGORITHM", "VARIABLE"};
        String secretWord = words[random.nextInt(words.length)];

        boolean[] revealed = new boolean[secretWord.length()];
        int attemptsLeft = 6;
        int score = 0;
        String usedLetters = "";

        System.out.println("=== ПОЛЕ ЧУДЕС: УГАДАЙ СЛОВО ===");

        while (attemptsLeft > 0 && !isWordRevealed(revealed)) {
            System.out.print("\nСлово: ");
            printWord(secretWord, revealed);
            System.out.println("Очки: " + score + " | Осталось попыток: " + attemptsLeft);
            System.out.print("Введи одну заглавную букву (A-Z): ");

            String input = scanner.nextLine().trim();

            if (input.length() != 1 || input.charAt(0) < 'A' || input.charAt(0) > 'Z') {
                System.out.println("Некорректный ввод! Нужна ОДНА заглавная буква от A до Z (проверь CapsLock).");
                continue;
            }

            char guess = input.charAt(0);

            if (usedLetters.indexOf(guess) != -1) {
                System.out.println("Буква '" + guess + "' уже была! Попытки и очки не трогаю.");
                continue;
            }

            usedLetters += guess;

            int matches = 0;
            for (int i = 0; i < secretWord.length(); i++) {
                if (secretWord.charAt(i) == guess) {
                    revealed[i] = true;
                    matches++;
                }
            }

            if (matches > 0) {
                int earned = matches * 10;
                score += earned;
                System.out.println("Есть такая буква! Открыто позиций: " + matches + " (+" + earned + " очков)");
            } else {
                attemptsLeft--;
                System.out.println("Такой буквы нет. Минус одна попытка!");
            }
        }

        System.out.println("\n=== ИТОГ ===");
        if (isWordRevealed(revealed)) {
            System.out.println("Красава! Ты отгадал слово: " + secretWord);
        } else {
            System.out.println("Попытки кончились! Загаданное слово было: " + secretWord);
        }
        System.out.println("Твой финальный счёт: " + score);
        scanner.close();
    }

    static void printWord(String word, boolean[] revealed) {
        for (int i = 0; i < word.length(); i++) {
            if (revealed[i]) {
                System.out.print(word.charAt(i));
            } else {
                System.out.print("_");
            }
        }
        System.out.println();
    }

    static boolean isWordRevealed(boolean[] revealed) {
        for (int i = 0; i < revealed.length; i++) {
            if (!revealed[i]) {
                return false;
            }
        }
        return true;
    }
}