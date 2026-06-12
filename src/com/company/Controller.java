package com.company;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Controller {
    private static final int WIDTH = 20;
    private static final int HEIGHT = 10;
    private static final int SQUARE_SIZE = 50;
    private static final int FPS = 10;
    private static final int FRAME_WIDTH = WIDTH * SQUARE_SIZE;
    private static final int FRAME_HEIGHT = HEIGHT * SQUARE_SIZE;

    private View view;
    private Graphics graphics;
    private Position applePosition;
    private Direction direction = Direction.RIGHT;
    private Direction previousDirection = direction;
    private List<Position> snakePositions = new ArrayList<>();

    private int highScore = 0;
    private static final String HIGH_SCORE_FILE = "highscore.txt";

    public Controller() {
        loadHighScore();
    }

    private void loadHighScore() {
        try {
            if (Files.exists(Paths.get(HIGH_SCORE_FILE))) {
                String content = Files.readAllLines(Paths.get(HIGH_SCORE_FILE)).get(0);
                highScore = Integer.parseInt(content.trim());
            }
        } catch (Exception e) {
            highScore = 0;
        }
    }

    private void saveHighScore() {
        try {
            Files.write(Paths.get(HIGH_SCORE_FILE), String.valueOf(highScore).getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int getScore() {
        return snakePositions.size() - 1;
    }

    public int getHighScore() {
        return highScore;
    }

    public void start() {
        view.create(FRAME_WIDTH, FRAME_HEIGHT);
        snakePositions.clear();
        snakePositions.add(new Position(0, 0));
        direction = Direction.RIGHT;
        randomizeApplePosition();
        new Thread(this::run).start();
    }

    public void setView(View view) {
        this.view = view;
    }

    public void handleKeyPress(int keyCode) {
        Direction nextDirection = previousDirection;
        switch (keyCode) {
            case KeyEvent.VK_W -> nextDirection = Direction.UP;
            case KeyEvent.VK_A -> nextDirection = Direction.LEFT;
            case KeyEvent.VK_S -> nextDirection = Direction.DOWN;
            case KeyEvent.VK_D -> nextDirection = Direction.RIGHT;
        }

        if (!previousDirection.isOpposite(nextDirection)) {
            direction = nextDirection;
        }
    }

    private void run() {
        while (true) {
            render();
            delay();
            Position newSnakeHead = new Position(snakePositions.get(0));
            newSnakeHead.move(direction);
            newSnakeHead.normalize(WIDTH, HEIGHT);
            previousDirection = direction;
            if (snakePositions.contains(newSnakeHead)) {
                if (getScore() > highScore) {
                    highScore = getScore();
                    saveHighScore();
                }
                view.gameOver();
                return;
            }
            snakePositions.add(0, newSnakeHead);
            if (newSnakeHead.equals(applePosition)) {
                randomizeApplePosition();
            } else {
                snakePositions.remove(snakePositions.size() - 1);
            }
        }
    }

    private void render() {
        BufferedImage image = new BufferedImage(FRAME_WIDTH, FRAME_HEIGHT, BufferedImage.TYPE_INT_RGB);
        graphics = image.getGraphics();

        graphics.setColor(new Color(30, 30, 40));
        graphics.fillRect(0, 0, FRAME_WIDTH, FRAME_HEIGHT);

        graphics.setColor(new Color(45, 45, 55));
        for (int i = 0; i <= WIDTH; i++) {
            graphics.drawLine(i * SQUARE_SIZE, 0, i * SQUARE_SIZE, FRAME_HEIGHT);
        }
        for (int i = 0; i <= HEIGHT; i++) {
            graphics.drawLine(0, i * SQUARE_SIZE, FRAME_WIDTH, i * SQUARE_SIZE);
        }

        drawCircle(applePosition, new Color(255, 60, 60)); // Apple
        drawSnake();
        
        // Score
        graphics.setFont(new Font("Consolas", Font.BOLD, 24));
        graphics.setColor(Color.WHITE);
        graphics.drawString("Score: " + getScore(), 20, 30);
        
        String highText = "High: " + highScore;
        FontMetrics fm = graphics.getFontMetrics();
        graphics.drawString(highText, FRAME_WIDTH - fm.stringWidth(highText) - 20, 30);
        
        view.setImageLabel(image);
    }

    private void drawSquare(Position position, Color color) {
        graphics.setColor(color);
        graphics.fillRoundRect(position.getX() * SQUARE_SIZE + 2, position.getY() * SQUARE_SIZE + 2, SQUARE_SIZE - 4, SQUARE_SIZE - 4, 15, 15);
    }

    private void drawCircle(Position position, Color color) {
        graphics.setColor(color);
        graphics.fillOval(position.getX() * SQUARE_SIZE + 5, position.getY() * SQUARE_SIZE + 5, SQUARE_SIZE - 10, SQUARE_SIZE - 10);
        
        // little stem
        graphics.setColor(new Color(0, 200, 0));
        graphics.fillRoundRect(position.getX() * SQUARE_SIZE + SQUARE_SIZE / 2 - 2, position.getY() * SQUARE_SIZE + 2, 4, 10, 2, 2);
    }

    private void delay() {
        try {
            Thread.sleep(1000 / FPS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private int random(int max) {
        return (int) (Math.random() * max);
    }

    private void randomizeApplePosition() {
        do {
            applePosition = new Position(random(WIDTH), random(HEIGHT));
        } while (snakePositions.contains(applePosition));
    }

    private void drawSnake() {
        for (int i = 0; i < snakePositions.size(); i++) {
            Position p = snakePositions.get(i);
            if (i == 0) {
                drawSquare(p, new Color(0, 200, 100));
            } else {
                drawSquare(p, new Color(0, 150, 50));
            }
        }
    }
}
