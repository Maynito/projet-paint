package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;
import com.mondessin.app.visitor.IVisitor;

import java.awt.Graphics;

public class RedoButton extends Abouton {

    public RedoButton(int longueur, int largeur, IBehaviorForme behavior) {
        super(longueur, largeur, "redo.png", behavior);
    }

    @Override
    public void accept(IVisitor visitor) {
        visitor.visiter(this);
    }

    @Override
    public boolean estDansZone(int x, int y) {
        return (x >= getX() && x <= getX() + getLongueur() && y >= getY() && y <= getY() + getLargeur());
    }

    @Override
    public int getLargeur() {
        return super.getLargeur();
    }

    @Override
    public int getLongueur() {
        return super.getLongueur();
    }

    @Override
    public int getRayon() {
        return 0; // Not applicable for RedoButton
    }

}