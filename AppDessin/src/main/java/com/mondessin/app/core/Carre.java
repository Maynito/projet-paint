package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;
import com.mondessin.app.visitor.IVisitor;

public class Carre extends AForme {

    private int longueur, largeur;
    private int originalLongueur, originalLargeur;

    private int compositeX, compositeY;

    public Carre(int longueur, int largeur, IBehaviorForme behavior) {
        super(behavior);
        this.longueur = longueur;
        this.largeur = largeur;
        this.originalLongueur = longueur;
        this.originalLargeur = largeur;
    }

    @Override
    public int getLongueur() {
        return longueur;
    }

    @Override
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

    @Override
    public void accept(IVisitor visitor) {
        visitor.visiter(this);
    }

    @Override
    public boolean estDansZone(int x, int y) {
        return (x >= getX() && x <= getX() + longueur && y >= getY() && y <= getY() + largeur);
    }

    @Override
    public void setLongueur(int longueur) {
        this.longueur = longueur;
    }

    @Override
    public void setLargeur(int largeur) {
        this.largeur = largeur;
    }

    @Override
    public void setRayon(int rayon) {

    }

    @Override
    public void resizeToFit(int maxSize) {
        originalLargeur = largeur;
        originalLongueur = longueur;
        int max = Math.max(longueur, largeur);
        if (max > maxSize) {
            double scale = (double) maxSize / max;
            longueur = (int) (longueur * scale);
            largeur = (int) (largeur * scale);
        }
    }

    @Override
    public void restoreOriginalSize() {
        longueur = originalLongueur;
        largeur = originalLargeur;
    }

    public int getCompositeX() {
        return compositeX;
    }

    public void setCompositeX(int compositeX) {
        this.compositeX = compositeX;
    }

    public int getCompositeY() {
        return compositeY;
    }

    public void setCompositeY(int compositeY) {
        this.compositeY = compositeY;
    }


}
