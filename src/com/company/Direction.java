package com.company;

public enum Direction {
    UP(0, -1),
    LEFT(-1, 0),
    RIGHT(1, 0),
    DOWN(0, 1);

    private final int dx;
    private final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int getDx() {
        return dx;
    }

    public boolean isOpposite(Direction direction) {
        return direction.dx == -dx && direction.dy == -dy;
    }

    public int getDy() {
        return dy;
    }
}
