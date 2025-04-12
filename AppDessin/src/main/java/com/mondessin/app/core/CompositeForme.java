package com.mondessin.app.core;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import org.w3c.dom.css.Rect;

import com.mondessin.app.visitor.IVisitor;
import com.mondessin.app.behavior.IBehaviorForme;
import com.mondessin.app.behavior.CompositeBehavior;

public class CompositeForme extends AForme{
    private List<AForme> formes = new ArrayList<>();

    int endX, endY;
    int originalX, originalY, originalEndX, originalEndY;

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
            if (forme instanceof CompositeForme) {
                CompositeForme composite = (CompositeForme) forme;
                if (composite.estDansZone(x, y)) {
                    return true;
                }
            } else if (forme.estDansZone(x, y)) {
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
        this.originalX = this.x;
        this.originalY = this.y;
        this.originalEndX = this.endX;
        this.originalEndY = this.endY;
    
        int width = endX - x;
        int height = endY - y;
    
        double scale = 1.0;
        if (Math.max(width, height) > maxSize) {
            scale = (double) maxSize  / Math.max(width, height);
        }
    
        for (AForme f : formes) {

            f.setCompositeX(f.getX() - x);
            f.setCompositeY(f.getY() - y);

            int relativeX = f.getX() - x;
            int relativeY = f.getY() - y;

            int newRelativeX = (int) (relativeX * scale);
            int newRelativeY = (int) (relativeY * scale);

            f.setX(x + newRelativeX);
            f.setY(y + newRelativeY);

            int newMaxSize = (int) (maxSize * scale);
            f.resizeToFit(newMaxSize);
        }
    
        updateContour();
    }


    @Override
    public void restoreOriginalSize() {
        this.x = originalX;
        this.y = originalY;
        this.endX = originalEndX;
        this.endY = originalEndY;

        for (AForme f : formes) {
            f.restoreOriginalSize();
            f.setX(f.getX() + f.getCompositeX());
            f.setY(f.getY() + f.getCompositeY());
        }

        updateContour();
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
