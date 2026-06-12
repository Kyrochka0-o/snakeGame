package com.company;

public class Position {
    private int x;
    private int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Position(Position position){
        this(position.x,  position.y);
    }

    public void move(Direction direction) {
        x += direction.getDx();
        y += direction.getDy();
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public boolean equals(Object obj) {
        Position position = (Position) obj;
        return x == position.x && y == position.y;
    }

    public void normalize(int width, int height) {
        x = Math.floorMod(x, width);
        y = Math.floorMod(y, height);
    }
}
