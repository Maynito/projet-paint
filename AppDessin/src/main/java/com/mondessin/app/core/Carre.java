package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;

public class Carre extends AForme {

    private int longueur, largeur;

    public Carre(int longueur, int largeur, IBehaviorForme behavior) {
        super(behavior);
        this.longueur = longueur;
        this.largeur = largeur;
    }

    public int getLongueur() {
        return longueur;
    }

    public int getLargeur() {
        return largeur;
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

}
