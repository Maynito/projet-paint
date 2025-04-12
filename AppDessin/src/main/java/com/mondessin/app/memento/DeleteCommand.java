package com.mondessin.app.memento;

import com.mondessin.app.core.AForme;
import com.mondessin.app.core.GestionnaireFormes;
import com.mondessin.app.core.Carre;
import com.mondessin.app.core.Cercle;

public class DeleteCommand implements Command {

    private final AForme forme;
    private final Memento memento;
    private final GestionnaireFormes gestionnaireFormes;

    public DeleteCommand(AForme forme, GestionnaireFormes gestionnaireFormes, Memento memento) {
        this.forme = forme;
        this.memento = memento;
        this.gestionnaireFormes = gestionnaireFormes;
    }

    @Override
    public void execute() {
        gestionnaireFormes.supprimerForme(forme);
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
        gestionnaireFormes.ajouterForme(forme);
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
