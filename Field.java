import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;


public class Field extends JPanel {
    private final int SIZE;
    private final int WIDTH;
    private final int HEIGHT;
    private Snake snake;
    private Apple apple;
    private Timer timer;
    private Runnable onGameOver;
    private Runnable onExit;
    private boolean gameStarted = false;

    public Field(int width, int height, int size) {
        this.WIDTH = width;
        this.HEIGHT = height;
        this.SIZE = size;
        this.setPreferredSize(new Dimension(width, height));
        this.setBackground(Color.BLACK);
        setupKeyBindings();
        timer = new Timer(150, e -> moveSnake());
        startGame();
    }

    public void startGame() {
        gameStarted = false;
        snake = new Snake(WIDTH / 2 / SIZE, HEIGHT / 2 / SIZE, WIDTH / SIZE, HEIGHT / SIZE);
        apple = new Apple(WIDTH, HEIGHT, SIZE);
        apple.setApple(snake);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGrid(g);
        drawSnakeHead(g);
        drawSnakeBody(g);
        drawApple(g);
    }

    private void setupKeyBindings() {
        InputMap input = getInputMap(
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );
        ActionMap actions = getActionMap();

        input.put(KeyStroke.getKeyStroke("UP"), "up");
        input.put(KeyStroke.getKeyStroke("DOWN"), "down");
        input.put(KeyStroke.getKeyStroke("LEFT"), "left");
        input.put(KeyStroke.getKeyStroke("RIGHT"), "right");
        input.put(KeyStroke.getKeyStroke("ESCAPE"), "esc");
        input.put(KeyStroke.getKeyStroke("SPACE"), "space");

        actions.put("up", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                changeDirection(Direction.UP);
            }
        });

        actions.put("down", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                changeDirection(Direction.DOWN);
            }
        });

        actions.put("left", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                changeDirection(Direction.LEFT);
            }
        });

        actions.put("right", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                changeDirection(Direction.RIGHT);
            }
        });

        actions.put("esc", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                timer.stop();
                onExit.run();
            }
        });

        actions.put("space", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                if(timer.isRunning()){
                    timer.stop();
                }else{
                    timer.start();
                }
            }
        });
    }

    private void drawGrid(Graphics g) {
        g.setColor(Color.GRAY);

        int columns = getWidth() / SIZE;
        int rows = getHeight() / SIZE;

        for (int x = 0; x <= columns; x++) {
            int pixelX = x * SIZE;
            g.drawLine(pixelX, 0, pixelX, getHeight() - 1);
        }

        for (int y = 0; y <= rows; y++) {
            int pixelY = y * SIZE;
            g.drawLine(0, pixelY, getWidth() - 1, pixelY);
        }

        g.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
    }

    private void drawSnakeHead(Graphics g) {
        g.setColor(new Color(0, 128, 0));
        int x = snake.getXPos() * SIZE;
        int y = snake.getYPos() * SIZE;
        g.fillRect(x, y, SIZE, SIZE);
    }

    private void drawSnakeBody(Graphics g) {
        g.setColor(Color.GREEN);
        for (Integer[] pos : snake.getBody()) {
            int x = pos[0] * SIZE;
            int y = pos[1] * SIZE;
            g.fillRect(x, y, SIZE, SIZE);
        }
    }

    private void drawApple(Graphics g) {
        g.setColor(Color.RED);
        int x = apple.getXPos() * SIZE;
        int y = apple.getYPos() * SIZE;
        g.fillRect(x, y, SIZE, SIZE);
    }

    private void changeDirection(Direction direction) {
        snake.setDirection(direction);
        if (!gameStarted) {
            gameStarted = true;
            timer.start();
        }
    }

    private void moveSnake() {
        snake.move();

        if (snake.eatsSnake(snake)) {
            timer.stop();
            onGameOver.run();
            return;
        }

        if (snake.eatsApple(apple)) {
            snake.grow();
            apple.setApple(snake);
        }
        repaint();
    }

    public void setOnGameOver(Runnable onGameOver) {
        this.onGameOver = onGameOver;
    }

    public void setOnExit(Runnable onExit) {
        this.onExit = onExit;
    }

    public void resumeGame() {
        timer.start();
    }

    public int getPoints() {
        return snake.getBody().size();
    }

}
