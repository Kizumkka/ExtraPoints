import java.util.Random;
import java.util.Scanner;

public class BattleShip {
    static final int SIZE = 10;
    static final char WATER = '.';
    static final char SHIP = 'S';
    static final char HIT = 'X';
    static final char MISS = 'o';

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        char[][] playerBoard = new char[SIZE][SIZE];
        char[][] computerBoard = new char[SIZE][SIZE];

        initBoard(playerBoard);
        initBoard(computerBoard);

        // 1. Расставляем корабли (по 3 штуки)
        System.out.println("=== МОРСКОЙ БОЙ: РАССТАНОВКА ===");
        placePlayerShips(playerBoard, scanner, 3);
        placeComputerShips(computerBoard, random, 3);

        int playerShips = 3;
        int computerShips = 3;
        int validPlayerShots = 0;

        while (playerShips > 0 && computerShips > 0) {
            System.out.println("\n--- ТВОЁ ПОЛЕ ---");
            printBoard(playerBoard, false);
            System.out.println("--- ПОЛЕ КОМПЬЮТЕРА ---");
            printBoard(computerBoard, true); // true = прячем корабли компа

            while (true) {
                System.out.print("Твой выстрел (строка и столбец 0-9 через пробел): ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Эй, вводи цифры, а не буквы! Попробуй ещё раз.");
                    scanner.next(); // сжираем мусор из буфера
                    continue;
                }
                int r = scanner.nextInt();
                if (!scanner.hasNextInt()) {
                    System.out.println("Вторую координату забыл! Вводи оба числа заново.");
                    scanner.next();
                    continue;
                }
                int c = scanner.nextInt();

                if (r < 0 || r >= SIZE || c < 0 || c >= SIZE) {
                    System.out.println("Мимо карты! Координаты строго от 0 до 9.");
                    continue;
                }
                if (computerBoard[r][c] == HIT || computerBoard[r][c] == MISS) {
                    System.out.println("Ты сюда уже палил! Не трать снаряды, бей в другое место.");
                    continue;
                }

                validPlayerShots++;
                if (computerBoard[r][c] == SHIP) {
                    System.out.println("БАМ! Попадание!");
                    computerBoard[r][c] = HIT;
                    computerShips--;
                } else {
                    System.out.println("Бульк... Мимо.");
                    computerBoard[r][c] = MISS;
                }
                break;
            }

            if (computerShips == 0) break;

            int compR, compC;
            do {
                compR = random.nextInt(SIZE);
                compC = random.nextInt(SIZE);
            } while (playerBoard[compR][compC] == HIT || playerBoard[compR][compC] == MISS);

            System.out.println("Выстрел компьютера: строка " + compR + ", столбец " + compC);
            if (playerBoard[compR][compC] == SHIP) {
                System.out.println("Компьютер подбил твой корабль!");
                playerBoard[compR][compC] = HIT;
                playerShips--;
            } else {
                System.out.println("Компьютер промазал.");
                playerBoard[compR][compC] = MISS;
            }
        }

        System.out.println("\n=== ИГРА ОКОНЧЕНА ===");
        if (computerShips == 0) {
            System.out.println("Победа! Ты разнёс флот железяки!");
        } else {
            System.out.println("Поражение... Компьютер отправил тебя на дно.");
        }
        System.out.println("Сделано точных выстрелов (без учёта ошибок ввода): " + validPlayerShots);
        scanner.close();
    }

    static void initBoard(char[][] board) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = WATER;
            }
        }
    }

    static void placePlayerShips(char[][] board, Scanner scanner, int count) {
        int placed = 0;
        while (placed < count) {
            System.out.print("Поставь корабль #" + (placed + 1) + " (строка столбец 0-9): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Нужны числа!");
                scanner.next();
                continue;
            }
            int r = scanner.nextInt();
            if (!scanner.hasNextInt()) {
                System.out.println("Нужно два числа!");
                scanner.next();
                continue;
            }
            int c = scanner.nextInt();

            if (r < 0 || r >= SIZE || c < 0 || c >= SIZE) {
                System.out.println("За пределами океана! Только 0-9.");
            } else if (board[r][c] == SHIP) {
                System.out.println("Тут уже стоит твой корабль! Не ставь их друг на друга.");
            } else {
                board[r][c] = SHIP;
                placed++;
            }
        }
    }

    static void placeComputerShips(char[][] board, Random random, int count) {
        int placed = 0;
        while (placed < count) {
            int r = random.nextInt(SIZE);
            int c = random.nextInt(SIZE);
            if (board[r][c] != SHIP) {
                board[r][c] = SHIP;
                placed++;
            }
        }
    }

    static void printBoard(char[][] board, boolean hideShips) {
        System.out.print("  ");
        for (int i = 0; i < SIZE; i++) System.out.print(i + " ");
        System.out.println();

        for (int i = 0; i < SIZE; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < SIZE; j++) {
                char cell = board[i][j];
                if (hideShips && cell == SHIP) {
                    System.out.print(WATER + " ");
                } else {
                    System.out.print(cell + " ");
                }
            }
            System.out.println();
        }
    }
}