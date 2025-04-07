package com.mondessin.app.core;

import java.util.*;
import com.mondessin.app.observer.ListenerDessin;
import com.mondessin.app.observer.IObserver;
import com.mondessin.app.visitor.IDrawForme;
import com.mondessin.app.core.AForme;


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
        } else {
            System.out.println("La forme n'existe pas.");
        }
    }

    public List<AForme> getFormes() {
        return formes;
    }
}