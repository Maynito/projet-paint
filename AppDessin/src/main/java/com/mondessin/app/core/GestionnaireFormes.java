package com.mondessin.app.core;

import java.util.*;
import com.mondessin.app.visitor.IVisitor;



public class GestionnaireFormes extends AObservable {

    private List<AForme> formes = new ArrayList<>();
    private Set<AForme> formeAjoutees = new HashSet<>();

    public void ajouterForme(AForme forme) {
        if (!formeAjoutees.contains(forme)) {
            formes.add(forme);
            formeAjoutees.add(forme);
            notifyObservers(forme);
        } else {
            System.out.println("La forme est déjà ajoutée.");
        }
    }

    public void supprimerForme(AForme forme) {
        if (formes.remove(forme)) {
            formeAjoutees.remove(forme);
            notifyObservers(forme);
        }
    }

    public List<AForme> getFormes() {
        return formes;
    }

    public void deplacerForme(AForme forme, int x, int y) {
        forme.setX(x);
        forme.setY(y);
        notifyObservers(forme);
    }


    public void accept(IVisitor visiteur) {
        for (AForme forme : formes) {
            forme.accept(visiteur);
        }
    }

    public int getX(){
        return 0;
    }

    public int getY(){
        return 0;
    }

    public int getLongueur() {
        return 0;
    }

    public int getLargeur() {
        return 0;
    }

    public int getRayon() {
        return 0;
    }

    public boolean estDansZone(int x, int y) {
        for (AForme forme : formes) {
            if (forme.estDansZone(x, y)) {
                return true;
            }
        }
        return false;
    }

}