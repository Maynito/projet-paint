package com.mondessin.app.memento;

import com.mondessin.app.core.AForme;
import com.mondessin.app.core.Carre;
import com.mondessin.app.core.Cercle;

public class Memento {

    private int x, y, longueur, largeur, rayon;
    private String color;
    

    public Memento(int x, int y, int longueur, int largeur, String color, int rayon) {
        this.x = x;
        this.y = y;
        this.longueur = longueur;
        this.largeur = largeur;
        this.color = color;
        this.rayon = rayon;
    }

    public void restore(AForme forme) {
        forme.setX(x);
        forme.setY(y);
        if (forme instanceof Carre) {
            ((Carre) forme).setLongueur(longueur);
            ((Carre) forme).setLargeur(largeur);
        } else if (forme instanceof Cercle) {
            ((Cercle) forme).setRayon(rayon);
        }
        forme.getBehavior().setColor(color);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getLongueur() {
        return longueur;
    }

    public int getLargeur() {
        return largeur;
    }

    public String getColor() {
        return color;
    }

    public int getRayon() {
        return rayon;
    }

    public void setRayon(int rayon) {
        this.rayon = rayon;
    }

}
