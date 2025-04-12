package com.mondessin.app.behavior;

public class ContourDecorator implements IBehaviorForme {
    private final IBehaviorForme decorated; 
    private boolean hasContour = false; 
    private String contourColor = "#FF0000"; 

    public ContourDecorator(IBehaviorForme decorated) {
        this.decorated = decorated;
    }

    @Override
    public void setColor(String color) {
        decorated.setColor(color);
    }

    @Override
    public String getColor() {
        return decorated.getColor();
    }

    @Override
    public int getX() {
        return decorated.getX();
    }

    @Override
    public int getY() {
        return decorated.getY();
    }

    @Override
    public void setX(int x) {
        decorated.setX(x);
    }

    @Override
    public void setY(int y) {
        decorated.setY(y);
    }

    @Override
    public IBehaviorForme clone() throws CloneNotSupportedException {
        return new ContourDecorator(decorated.clone());
    }

    @Override
    public boolean isClonable() {
        return decorated.isClonable();
    }

    @Override
    public void setClonable(boolean clonable) {
        decorated.setClonable(clonable);
    }

    public boolean hasContour() {
        return hasContour;
    }

    public void setContour(boolean hasContour) {
        this.hasContour = hasContour;
    }

    public String getContourColor() {
        return contourColor;
    }

    public void setContourColor(String contourColor) {
        this.contourColor = contourColor;
    }
}
