package com.mondessin.app.behavior;

public abstract class ABehaviorForme implements IBehaviorForme {
    
    protected int x, y;

    protected String color;
    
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