package com.mondessin.app.memento;

import com.mondessin.app.core.AForme;
import com.mondessin.app.core.GestionnaireFormes;
import com.mondessin.app.core.Carre;
import com.mondessin.app.core.Cercle;
import com.mondessin.app.observer.IObserver;
import java.awt.Canvas;

public class DeleteCommand implements Command {

    private final AForme forme;
    private final Memento memento;
    private final GestionnaireFormes gestionnaireFormes;
    private Canvas canvas;

    public DeleteCommand(AForme forme, GestionnaireFormes gestionnaireFormes, Memento memento, Canvas canvas) {
        this.forme = forme;
        this.memento = memento;
        this.gestionnaireFormes = gestionnaireFormes;
        this.canvas = canvas;
    }

    @Override
    public void execute() {
        gestionnaireFormes.supprimerForme(forme, canvas);
    }

    @Override
    public void undo() {
        forme.setX(memento.getX());
        forme.setY(memento.getY());
        if (forme instanceof Carre) {
            ((Carre) forme).setLongueur(memento.getLongueur());
            ((Carre) forme).setLargeur(memento.getLargeur());
        } else if (forme instanceof Cercle) {
            ((Cercle) forme).setRayon(memento.getRayon());
        }
        forme.getBehavior().setColor(memento.getColor());
        gestionnaireFormes.ajouterForme(forme, canvas);
    }

    @Override
    public void redo() {
        execute();
    }

    @Override
    public boolean isUndoable() {
        return true;
    }

    @Override
    public boolean isRedoable() {
        return true;
    }
    
}
