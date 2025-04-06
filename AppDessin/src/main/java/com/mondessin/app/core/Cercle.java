package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;
import com.mondessin.app.visitor.IDrawForme;

public class Cercle extends AForme {

    private int rayon;

    public Cercle(int rayon, IBehaviorForme behavior) {
        super(behavior);
        this.rayon = rayon;
    }

    public int getRayon() {
        return rayon;
    }

    public int getX() {
        return behavior.getX();
    }

    public int getY() {
        return behavior.getY();
    }

    public String getColor() {
        return behavior.getColor();
    }

    @Override
    public void accept(IDrawForme visitor) {
        visitor.visiter(this);
    }

}

