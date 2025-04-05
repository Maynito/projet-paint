package com.mondessin.app.observer;

public class ListenerDessin implements IObserver {
    @Override
    public void update() {
        // TODO : Mettre à jour l'affichage
        System.out.println("L'affichage a été mis à jour.");
    }
}