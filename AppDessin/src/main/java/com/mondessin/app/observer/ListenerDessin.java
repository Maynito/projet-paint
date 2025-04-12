package com.mondessin.app.observer;

import com.mondessin.app.visitor.IDrawForme;


import com.mondessin.app.core.AForme;

public class ListenerDessin implements IObserver {

    private IDrawForme visiteur;

    public ListenerDessin(IDrawForme visiteur) {
        System.err.println("ListenerDessin constructor called");
        this.visiteur = visiteur;
    }


    public void update(AForme forme) {
        forme.accept(visiteur);
    }
}