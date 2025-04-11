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
        int width = getEndX() - getX();
        int height = getEndY() - getY();
        int max = Math.max(width, height);

        if (max > maxSize) {
            double scale = (double) maxSize / max;
            for(AForme forme : formes) {
                forme.resizeToFit((int) (maxSize * scale));
                int dx = forme.getX() - getX();
                int dy = forme.getY() - getY();
                forme.setX(getX() + (int)(dx * scale));
                forme.setY(getY() + (int)(dy * scale));
            }
        }
    }

    @Override
    public void restoreOriginalSize() {
        for (AForme forme : formes) {
            forme.restoreOriginalSize();
        }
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

    public void updateContour() {
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;

        for (AForme forme : formes) {
            if (forme.getX() < minX) {
                minX = forme.getX();
            }
            if (forme.getY() < minY) {
                minY = forme.getY();
            }
            if (forme.getX() + forme.getLongueur() > maxX) {
                maxX = forme.getX() + forme.getLongueur();
            }
            if (forme.getY() + forme.getLargeur() > maxY) {
                maxY = forme.getY() + forme.getLargeur();
            }
        }

        setX(minX);
        setY(minY);
        setEndX(maxX);
        setEndY(maxY);
    }

}
