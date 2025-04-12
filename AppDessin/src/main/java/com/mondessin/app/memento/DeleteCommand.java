package com.mondessin.app.memento;

import com.mondessin.app.core.AForme;
import com.mondessin.app.core.GestionnaireFormes;
import com.mondessin.app.core.Carre;
import com.mondessin.app.core.Cercle;
import com.mondessin.app.core.CompositeForme;

public class DeleteCommand implements Command {

    private final AForme forme;
    private final Memento memento;
    private final GestionnaireFormes gestionnaireFormes;
    private MementoComposite mementoComposite;

    public DeleteCommand(AForme forme, GestionnaireFormes gestionnaireFormes, Memento memento, MementoComposite mementoComposite) {
        this.forme = forme;
        this.memento = memento;
        this.gestionnaireFormes = gestionnaireFormes;
        this.mementoComposite = mementoComposite;
    }

    @Override
    public void execute() {
        gestionnaireFormes.supprimerForme(forme);
    }

    @Override
    public void undo() {
        if (mementoComposite != null) {
            mementoComposite.restore(forme);
            CompositeForme composite = (CompositeForme) forme;
            composite.updateContour();
        } else {
            memento.restore(forme);
        }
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
