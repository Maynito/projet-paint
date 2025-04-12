package com.mondessin.app.behavior;

import java.io.Serializable;

public class ABehaviorForme implements IBehaviorForme, Cloneable, Serializable {
    
    private static final long serialVersionUID = 1L;

    protected int x, y;

    protected boolean clonable;

    protected String color;

    public ABehaviorForme(int x, int y, String color, boolean clonable) {
        this.clonable = clonable;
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

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    @Override
    public ABehaviorForme clone() throws CloneNotSupportedException {
        return (ABehaviorForme) super.clone();
    }

    public boolean isClonable() {
        return clonable;
    }

    public void setClonable(boolean clonable) {
        this.clonable = clonable;
    }


}