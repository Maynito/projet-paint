package com.mondessin.app.observer;

import com.mondessin.app.visitor.IDrawForme;

import java.awt.Canvas;

import com.mondessin.app.core.AForme;

public class ListenerDessin implements IObserver {

    private IDrawForme visiteur;

    public ListenerDessin(IDrawForme visiteur) {
        this.visiteur = visiteur;
    }

    @Override
    public void update(AForme forme, Canvas canvas) {
        forme.accept(visiteur);
        canvas.repaint();   
    }
}