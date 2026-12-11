import java.util.Scanner;

public class MazeExplorer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] maze = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 1, 0, 0, 1},
                {1, 1, 0, 1, 0, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 2, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };

        int playerRow = 1;
        int playerCol = 1;
        int moves = 0;

        System.out.println("=== ЛАБИРИНТ ===");
        System.out.println("Легенда: # стена, пробел путь, E выход, P игрок");
        System.out.println("Команды: up, down, left, right, exit");

        while (true) {
            printMaze(maze, playerRow, playerCol);
            System.out.println("Успешных ходов: " + moves);
            System.out.print("Твой ход: ");

            String command = scanner.nextLine().trim().toLowerCase();

            if (command.equals("exit")) {
                System.out.println("Ты сдался и вышел из лабиринта. Сделано ходов: " + moves);
                break;
            }

            int nextRow = playerRow;
            int nextCol = playerCol;

            if (command.equals("up")) {
                nextRow--;
            } else if (command.equals("down")) {
                nextRow++;
            } else if (command.equals("left")) {
                nextCol--;
            } else if (command.equals("right")) {
                nextCol++;
            } else {
                System.out.println("Неизвестная команда! Пиши только up, down, left, right или exit.");
                continue;
            }

            if (nextRow < 0 || nextRow >= maze.length || nextCol < 0 || nextCol >= maze[0].length) {
                System.out.println("Туда нельзя — край света! Позиция и ходы не изменились.");
                continue;
            }

            if (maze[nextRow][nextCol] == 1) {
                System.out.println("Бум! Лбом об стену (#). Позиция и ходы не изменились.");
                continue;
            }

            playerRow = nextRow;
            playerCol = nextCol;
            moves++;

            if (maze[playerRow][playerCol] == 2) {
                printMaze(maze, playerRow, playerCol);
                System.out.println("ПОБЕДА! Ты нашёл выход из лабиринта за " + moves + " ходов!");
                break;
            }
        }

        scanner.close();
    }

    static void printMaze(int[][] maze, int pRow, int pCol) {
        System.out.println();
        for (int r = 0; r < maze.length; r++) {
            for (int c = 0; c < maze[r].length; c++) {
                if (r == pRow && c == pCol) {
                    System.out.print("P");
                } else if (maze[r][c] == 1) {
                    System.out.print("#");
                } else if (maze[r][c] == 2) {
                    System.out.print("E");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}