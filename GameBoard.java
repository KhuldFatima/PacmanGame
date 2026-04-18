import java.util.*;

public class GameBoard {

    private static final char WALL = '*';

    private char[][] maze;
    private Pacman pacman;
    private List<Ghost> ghosts;
    private List<Food> foods;
    private boolean gameOver = false;
    private int height;
    private int width;

    public GameBoard() {
        String[] map = {
                "********************",
                "*........*.........*",
                "*.****...*...****..*",
                "*..................*",
                "*.****.*****.****..*",
                "*..................*",
                "********************"
        };

        height = map.length;
        width = map[0].length();
        maze = new char[height][width];

        for (int i = 0; i < height; i++) {
            maze[i] = map[i].toCharArray();
        }

        pacman = new Pacman(1, 1);

        ghosts = new ArrayList<>();
        ghosts.add(new Ghost(10, 3));
        ghosts.add(new Ghost(15, 4));

        foods = new ArrayList<>();
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (maze[i][j] == '.') {
                    foods.add(new Food(j, i));
                    maze[i][j] = ' ';
                }
            }
        }

        foods.removeIf(f -> (f.getX() == pacman.getX() && f.getY() == pacman.getY()));
        for (Ghost g : ghosts) {
            foods.removeIf(f -> (f.getX() == g.getX() && f.getY() == g.getY()));
        }
    }

    public void printBoard() {
        char[][] display = new char[height][width];
        for (int i = 0; i < height; i++) {
            System.arraycopy(maze[i], 0, display[i], 0, width);
        }

        for (Food f : foods) {
            if (!f.isEaten()) {
                display[f.getY()][f.getX()] = '.';
            }
        }

        display[pacman.getY()][pacman.getX()] = 'P';
        for (Ghost g : ghosts) {
            display[g.getY()][g.getX()] = 'G';
        }

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                System.out.print(display[i][j]);
            }
            System.out.println();
        }
        System.out.println("Score: " + pacman.getScore());
        System.out.println("====================================");
    }

    public void movePacman(char dir) {
        int dx = 0, dy = 0;
        if (dir == 'W') dy = -1;
        else if (dir == 'S') dy = 1;
        else if (dir == 'A') dx = -1;
        else if (dir == 'D') dx = 1;

        int newX = pacman.getX() + dx;
        int newY = pacman.getY() + dy;

        if (newX >= 0 && newX < width && newY >= 0 && newY < height && maze[newY][newX] != WALL) {
            pacman.move(dx, dy);
            checkFood();
        } else {
            System.out.println(">>> Pacman bumped into * wall and stopped right beside it! <<<");
        }
    }

    private void checkFood() {
        List<Food> eatenFoods = new ArrayList<>();

        for (Food f : foods) {
            if (!f.isEaten() && f.getX() == pacman.getX() && f.getY() == pacman.getY()) {
                f.eat();
                pacman.addScore(f.getPoints());
                eatenFoods.add(f);
            }
        }

        foods.removeAll(eatenFoods);
    }

    public void moveGhosts() {
        Random rand = new Random();
        for (Ghost g : ghosts) {
            int dir = rand.nextInt(4);
            int dx = 0, dy = 0;
            if (dir == 0) dy = -1;
            else if (dir == 1) dy = 1;
            else if (dir == 2) dx = -1;
            else if (dir == 3) dx = 1;

            int newX = g.getX() + dx;
            int newY = g.getY() + dy;

            if (newX >= 0 && newX < width && newY >= 0 && newY < height && maze[newY][newX] != WALL) {
                g.move(dx, dy);
            }
        }
    }

    public void checkCollisions() {
        for (Ghost g : ghosts) {
            if (g.getX() == pacman.getX() && g.getY() == pacman.getY()) {
                gameOver = true;
                System.out.println("Game Over! Ghost caught you! Final Score: " + pacman.getScore());
                return;
            }
        }

        if (foods.isEmpty()) {
            gameOver = true;
            System.out.println("Congratulations! You Win! Final Score: " + pacman.getScore());
        }
    }

    public boolean isGameOver() {
        return gameOver;
    }
}