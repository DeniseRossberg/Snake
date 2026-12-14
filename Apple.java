import java.util.Random;

public class Apple {
    private int xPos;
    private int yPos;
    private final int WIDTH;
    private final int HEIGHT;
    private final int SIZE;

    public Apple(int width, int height, int size) {
        this.WIDTH = width;
        this.HEIGHT = height;
        this.SIZE = size;
    }

    public void setApple(Snake snake) {
        Random rand = new Random();

        do{
            xPos = rand.nextInt(WIDTH / SIZE);
            yPos = rand.nextInt(HEIGHT / SIZE);
        }while(snake.isOccupied(xPos, yPos, true));

    }

    public int getXPos() {
        return xPos;
    }

    public int getYPos() {
        return yPos;
    }

}
