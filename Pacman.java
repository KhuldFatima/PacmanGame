public class Pacman {
    private int x, y;
    private int score = 0;

    public Pacman(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getScore() { return score; }

    public void move(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public void addScore(int points) {
        score += points;
    }
}