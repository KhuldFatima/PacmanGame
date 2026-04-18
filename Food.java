public class Food {
    private int x, y;
    private int points = 10;
    private boolean eaten = false;

    public Food(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getPoints() { return points; }
    public boolean isEaten() { return eaten; }
    public void eat() { eaten = true; }
}