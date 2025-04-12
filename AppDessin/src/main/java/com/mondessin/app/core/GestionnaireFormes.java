package com.mondessin.app.core;

import java.util.*;
import com.mondessin.app.observer.ListenerDessin;
import com.mondessin.app.observer.IObserver;
import com.mondessin.app.visitor.IDrawForme;
import com.mondessin.app.core.AForme;

import java.awt.Canvas;


public class GestionnaireFormes extends AObservable {

    private List<AForme> formes = new ArrayList<>();
    private Set<AForme> formeAjoutees = new HashSet<>();

    public void ajouterForme(AForme forme, Canvas canvas) {
        if (!formeAjoutees.contains(forme)) {
            formes.add(forme);
            formeAjoutees.add(forme);
            notifyObservers(forme, canvas);
        } else {
            System.out.println("La forme est déjà ajoutée.");
        }
    }

    public void supprimerForme(AForme forme, Canvas canvas) {
        if (formes.remove(forme)) {
            formeAjoutees.remove(forme);
            notifyObservers(forme, canvas);
        }
    }

    public List<AForme> getFormes() {
        return formes;
    }

    public void deplacerForme(AForme forme, int x, int y, Canvas canvas) {
        if (formes.contains(forme)) {
            forme.setX(x);
            forme.setY(y);
            notifyObservers(forme, canvas);
        }
    }

}