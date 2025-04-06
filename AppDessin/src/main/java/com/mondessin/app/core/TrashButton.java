package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;
import com.mondessin.app.visitor.IDrawForme;

import java.awt.Graphics;

public class TrashButton extends Abouton {

    private int longueur;
    private int largeur;

    public TrashButton(int longueur, int largeur, IBehaviorForme behavior) {
        super("trash.png", behavior);
        this.longueur = longueur;
        this.largeur = largeur;
    }

    @Override
    public void accept(IDrawForme visitor) {
        visitor.visiter(this);
    }

    public int getX() {
        return behavior.getX();
    }

    public int getY() {
        return behavior.getY();
    }

    public int getLongueur() {
        return longueur;
    }

    public int getLargeur() {
        return largeur;
    }


}