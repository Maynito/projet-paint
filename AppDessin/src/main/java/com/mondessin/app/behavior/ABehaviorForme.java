package com.mondessin.app.behavior;

public abstract class ABehaviorForme implements IBehaviorForme {
    
    protected int x, y;

    protected String color;

    public ABehaviorForme(int x, int y, String color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public String getColor() {
        return color;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}