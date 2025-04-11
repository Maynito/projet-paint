package com.mondessin.app.core;

import java.util.ArrayList;
import java.util.List;
import com.mondessin.app.visitor.IVisitor;
import com.mondessin.app.behavior.IBehaviorForme;
import com.mondessin.app.behavior.CompositeBehavior;

public class CompositeForme extends AForme{
    private List<AForme> formes = new ArrayList<>();

    int endX, endY;

    public CompositeForme(int endX, int endY, IBehaviorForme behavior) {
        super(behavior);
        this.endX = endX;
        this.endY = endY;
    }

    public void ajouterForme(AForme forme) {
        formes.add(forme);
    }

    public void supprimerForme(AForme forme) {
        formes.remove(forme);
    }

    public List<AForme> getFormes() {
        return formes;
    }

    @Override
    public void accept(IVisitor visitor) {
        visitor.visiter(this);
    }

    @Override
    public boolean estDansZone(int x, int y) {
        for (AForme forme : formes) {
            if (forme.estDansZone(x, y)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int getLargeur() {
        // pas encore implémenté
        return 0;
    }

    @Override
    public int getLongueur() {
        // pas encore implémenté
        return 0;
    }

    @Override
    public void setLongueur(int longueur) {
        // pas encore implémenté
    }

    @Override
    public void setLargeur(int largeur) {
        // pas encore implémenté
    }

    @Override
    public void setRayon(int rayon) {
        // pas encore implémenté
    }

    @Override
    public void resizeToFit(int maxSize) {
        // pas encore implémenté
    }

    @Override
    public void restoreOriginalSize() {
        // pas encore implémenté
    }

    @Override
    public AForme clone() throws CloneNotSupportedException {
        CompositeForme copy = (CompositeForme) super.clone();
        copy.formes = new ArrayList<>();
        for (AForme forme : formes) {
            copy.ajouterForme(forme.clone());
        }
        return copy;
    }

    public int getEndX() {
        return endX;
    }

    public void setEndX(int endX) {
        this.endX = endX;
    }

    public int getEndY() {
        return endY;
    }

    public void setEndY(int endY) {
        this.endY = endY;
    }

    public void deplacer(int dx, int dy) {
        for (AForme forme : formes) {
            forme.setX(forme.getX() + dx);
            forme.setY(forme.getY() + dy);
        }
    }

}
