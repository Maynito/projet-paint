package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;
import com.mondessin.app.visitor.IVisitor;

public class Cercle extends AForme {

    private int rayon;
    private int originalRayon;

    private int compositeX, compositeY;

    public Cercle(int rayon, IBehaviorForme behavior) {
        super(behavior);
        this.rayon = rayon;
        this.originalRayon = rayon;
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
    public void accept(IVisitor visitor) {
        visitor.visiter(this);
    }

    @Override
    public boolean estDansZone(int x, int y) {
        int dx = x - (getX() + rayon / 2);
        int dy = y - (getY() + rayon / 2);
        return dx * dx + dy * dy <= (rayon / 2) * (rayon / 2);
    }

    @Override
    public int getLongueur() {
        return 2 * rayon;
    }

    @Override
    public int getLargeur() {
        return 2 * rayon;
    }

    @Override
    public void setLongueur(int longueur) {

    }

    @Override
    public void setLargeur(int largeur) {

    }

    @Override
    public void setRayon(int rayon) {
        this.rayon = rayon;
    }

    @Override
    public void resizeToFit(int maxSize) {
        if (rayon * 2 > maxSize) {
            originalRayon = rayon;
            rayon = maxSize;
        }
    }

    @Override
    public void restoreOriginalSize() {
        rayon = originalRayon;
    }
    
    public void setCompositeX(int compositeX) {
        this.compositeX = compositeX;
    }

    public void setCompositeY(int compositeY) {
        this.compositeY = compositeY;
    }

    public int getCompositeX() {
        return compositeX;
    }

    public int getCompositeY() {
        return compositeY;
    }


}

