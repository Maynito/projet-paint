package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;

public class Carre extends AForme {

    private int longueur, largeur;

    public Carre(int longueur, int largeur, IBehaviorForme behavior) {
        super(behavior);
        this.longueur = longueur;
        this.largeur = largeur;
    }
    
}
