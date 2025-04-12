package com.mondessin.app.behavior;

import java.io.Serializable;

public abstract class CompositeBehavior implements IBehaviorForme, Cloneable, Serializable {

    private static final long serialVersionUID = 1L;

    protected int beginX, beginY;
    protected String color;
    protected boolean clonable;

    public CompositeBehavior(int x, int y, String color, boolean clonable) {
        this.beginX = x;
        this.beginY = y;
        this.color = color;
        this.clonable = clonable;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public int getX() {
        return beginX;
    }

    public int getY() {
        return beginY;
    }

    public void setX(int x) {
        this.beginX = x;
    }

    public void setY(int y) {
        this.beginY = y;
    }

    @Override
    public CompositeBehavior clone() throws CloneNotSupportedException {
        return (CompositeBehavior) super.clone();
    }

    public boolean isClonable() {
        return clonable;
    }

    public void setClonable(boolean clonable) {
        this.clonable = clonable;
    }

}
