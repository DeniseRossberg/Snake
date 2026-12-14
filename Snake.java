import java.lang.reflect.Array;
import java.util.ArrayList;

public class Snake {
    private int xPos;
    private int yPos;
    private final int COLUMS;
    private final int ROWS;
    Direction direction;
    private ArrayList<Integer[]> body;

    public Snake(int xPos, int yPos, int columns, int rows) {
        this.xPos = xPos;
        this.yPos = yPos;
        this.COLUMS = columns;
        this.ROWS = rows;
        direction = Direction.RIGHT;
        this.body = new ArrayList<>();
    }

    public void move() {
        Integer[] previousPosition = {xPos, yPos};

        for (int i = 0; i < body.size(); i++) {
            Integer[] temp = body.get(i);
            body.set(i, previousPosition);
            previousPosition = temp;
        }

        switch (direction) {
            case LEFT -> this.xPos--;
            case RIGHT -> this.xPos++;
            case UP -> this.yPos--;
            case DOWN -> this.yPos++;
        }

        xPos = (xPos + COLUMS) % COLUMS;
        yPos = (yPos + ROWS) % ROWS;
    }

    public void setDirection(Direction direction) {
        if (this.direction == Direction.RIGHT && direction == Direction.LEFT) {
            return;
        } else if (this.direction == Direction.LEFT && direction == Direction.RIGHT) {
            return;
        } else if (this.direction == Direction.UP && direction == Direction.DOWN) {
            return;
        } else if (this.direction == Direction.DOWN && direction == Direction.UP) {
            return;
        }
        this.direction = direction;
    }

    public boolean eatsApple(Apple apple) {
        return this.xPos == apple.getXPos() && this.yPos == apple.getYPos();
    }

    public boolean eatsSnake(Snake snake) {
        return isOccupied(snake.getXPos(), snake.yPos, false);
    }

    public void grow() {
        switch (direction) {
            case RIGHT -> body.add(new Integer[]{xPos - 1, yPos});
            case LEFT -> body.add(new Integer[]{xPos + 1, yPos});
            case UP -> body.add(new Integer[]{xPos, yPos + 1});
            case DOWN -> body.add(new Integer[]{xPos, yPos - 1});
        }
    }

    public boolean isOccupied(int x, int y, boolean checkHead) {
        if (x == xPos && y == yPos && checkHead) {
            return true;
        }

        for (Integer[] segment : body) {
            if (segment[0] == x && segment[1] == y) {
                return true;
            }
        }
        return false;
    }

    public int getXPos() {
        return xPos;
    }

    public int getYPos() {
        return yPos;
    }

    public ArrayList<Integer[]> getBody() {
        return body;
    }

}
