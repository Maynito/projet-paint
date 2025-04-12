package com.mondessin.app.behavior;

public interface IBehaviorForme {
    
    void setColor(String color);
    
    String getColor();
    
    int getX();
    
    int getY();

    void setX(int x);

    void setY(int y);

    IBehaviorForme clone() throws CloneNotSupportedException;

    boolean isClonable();

    void setClonable(boolean clonable);

}
